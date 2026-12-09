package com.toutye;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonNode;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpTimeoutException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.DoubleSupplier;

/** Builds, sends and retries requests, and maps answers to models or exceptions. */
final class Requester {
    static final String USER_AGENT = "toutye-java/" + Toutye.VERSION;
    private static final Duration MAX_RETRY_AFTER = Duration.ofSeconds(60);
    private static final long BASE_DELAY_MS = 500;
    private static final long MAX_DELAY_MS = 8000;

    private final String apiKey;
    private final String baseUrl;
    private final Duration timeout;
    private final int maxRetries;
    private final HttpTransport transport;
    private final Sleeper sleeper;
    private final DoubleSupplier random;

    Requester(String apiKey, String baseUrl, Duration timeout, int maxRetries, HttpTransport transport, Sleeper sleeper, DoubleSupplier random) {
        this.apiKey = apiKey;
        this.baseUrl = baseUrl;
        this.timeout = timeout;
        this.maxRetries = maxRetries;
        this.transport = transport;
        this.sleeper = sleeper;
        this.random = random;
    }

    String baseUrl() {
        return baseUrl;
    }

    Duration timeout() {
        return timeout;
    }

    int maxRetries() {
        return maxRetries;
    }

    <T> T json(String method, String path, Map<String, String> query, Object body, Class<T> type, String idempotencyKey) {
        byte[] bytes = null;
        if (body != null) {
            try {
                bytes = Json.MAPPER.writeValueAsBytes(body);
            } catch (JsonProcessingException e) {
                throw new UncheckedIOException(e);
            }
        }
        return send(method, path, query, bytes, bytes == null ? null : "application/json", Json.MAPPER.constructType(type), idempotencyKey);
    }

    <T> T raw(String method, String path, Map<String, String> query, byte[] body, String contentType, Class<T> type, String idempotencyKey) {
        return send(method, path, query, body, contentType, Json.MAPPER.constructType(type), idempotencyKey);
    }

    private <T> T send(String method, String path, Map<String, String> query, byte[] body, String contentType, JavaType type, String idempotencyKey) {
        Map<String, String> headers = new LinkedHashMap<>();
        headers.put("Authorization", "Bearer " + apiKey);
        headers.put("User-Agent", USER_AGENT);
        headers.put("Accept", "application/json");
        if (contentType != null) {
            headers.put("Content-Type", contentType);
        }
        if (idempotencyKey != null) {
            headers.put("Idempotency-Key", idempotencyKey);
        }
        HttpTransport.Request request = new HttpTransport.Request(method, uri(path, query), headers, body, timeout);
        boolean eligible = "GET".equals(method) || "DELETE".equals(method) || ("POST".equals(method) && idempotencyKey != null);
        int attempts = 1 + maxRetries;
        for (int attempt = 1; ; attempt++) {
            HttpTransport.Response response;
            try {
                response = transport.send(request);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new ConnectionException("The request was interrupted.", e);
            } catch (IOException e) {
                ConnectionException error = connectionError(e);
                if (!eligible || attempt >= attempts || Thread.currentThread().isInterrupted()) {
                    throw error;
                }
                pause(delay(attempt, null), error);
                continue;
            }
            int status = response.getStatus();
            if (status >= 200 && status < 300) {
                return parse(response, type);
            }
            ToutyeException error = toError(response);
            boolean retryable = status == 429 || status >= 500;
            if (!retryable || !eligible || attempt >= attempts) {
                throw error;
            }
            pause(delay(attempt, parseRetryAfter(response.header("Retry-After"))), error);
        }
    }

    private void pause(Duration d, ToutyeException last) {
        try {
            sleeper.sleep(d);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            last.addSuppressed(e);
            throw last;
        }
    }

    /** The wait before retry n (1, 2, ...). */
    Duration delay(int n, Duration retryAfter) {
        if (retryAfter != null) {
            return retryAfter.compareTo(MAX_RETRY_AFTER) > 0 ? MAX_RETRY_AFTER : retryAfter;
        }
        long base = Math.min(BASE_DELAY_MS << Math.min(n - 1, 20), MAX_DELAY_MS);
        double factor = 0.75 + 0.25 * random.getAsDouble();
        return Duration.ofMillis(Math.round(base * factor));
    }

    private <T> T parse(HttpTransport.Response response, JavaType type) {
        byte[] body = response.getBody();
        try {
            return Json.MAPPER.readValue(body, type);
        } catch (IOException e) {
            throw new ToutyeException(response.getStatus(), "invalid_response",
                "The answer could not be read: " + e.getMessage(), null, response.header("X-Request-Id"), e);
        }
    }

    private ConnectionException connectionError(IOException e) {
        if (e instanceof HttpTimeoutException) {
            return new ConnectionException("No answer from Toutye within " + timeout.toMillis() + " ms.", e);
        }
        String why = e.getMessage() == null ? e.getClass().getSimpleName() : e.getMessage();
        return new ConnectionException("Could not reach Toutye: " + why, e);
    }

    /** Maps an error answer to its exception. */
    static ToutyeException toError(HttpTransport.Response response) {
        int status = response.getStatus();
        String requestId = response.header("X-Request-Id");
        byte[] bytes = response.getBody();
        String code = null;
        String message = null;
        String field = null;
        try {
            JsonNode error = bytes.length == 0 ? null : Json.MAPPER.readTree(bytes).get("error");
            if (error != null && error.isObject() && error.path("code").isTextual() && error.path("message").isTextual()) {
                code = error.get("code").asText();
                message = error.get("message").asText();
                field = error.path("field").isTextual() ? error.get("field").asText() : null;
            }
        } catch (IOException ignored) {
            // not JSON: described below
        }
        if (code == null) {
            code = "http_error";
            String text = new String(bytes, StandardCharsets.UTF_8).trim();
            if (text.length() > 200) {
                text = text.substring(0, 200);
            }
            message = "HTTP " + status + (text.isEmpty() ? "" : ": " + text);
        }
        switch (status) {
            case 400:
            case 422:
                return new ValidationException(status, code, message, field, requestId);
            case 401:
                return new AuthenticationException(status, code, message, field, requestId);
            case 403:
                return new PermissionException(status, code, message, field, requestId);
            case 404:
                return new NotFoundException(status, code, message, field, requestId);
            case 409:
                return new ConflictException(status, code, message, field, requestId);
            case 429:
                return new RateLimitException(status, code, message, field, requestId, parseRetryAfter(response.header("Retry-After")));
            default:
                if (status >= 500) {
                    return new ServerException(status, code, message, field, requestId);
                }
                return new ToutyeException(status, code, message, field, requestId, null);
        }
    }

    /** Retry-After as whole seconds or an HTTP-date; null when absent or unreadable. */
    static Duration parseRetryAfter(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        String v = value.trim();
        try {
            return Duration.ofSeconds(Math.max(0, Long.parseLong(v)));
        } catch (NumberFormatException e) {
            try {
                Duration d = Duration.between(Instant.now(), ZonedDateTime.parse(v, DateTimeFormatter.RFC_1123_DATE_TIME).toInstant());
                return d.isNegative() ? Duration.ZERO : d;
            } catch (DateTimeParseException e2) {
                return null;
            }
        }
    }

    private URI uri(String path, Map<String, String> query) {
        StringBuilder sb = new StringBuilder(baseUrl).append(path);
        if (query != null && !query.isEmpty()) {
            char sep = '?';
            for (Map.Entry<String, String> e : query.entrySet()) {
                if (e.getValue() == null) {
                    continue;
                }
                sb.append(sep).append(encode(e.getKey())).append('=').append(encode(e.getValue()));
                sep = '&';
            }
        }
        return URI.create(sb.toString());
    }

    /** Percent-encodes a query value or a path segment. */
    static String encode(String s) {
        return URLEncoder.encode(s, StandardCharsets.UTF_8).replace("+", "%20");
    }

    /** A path segment for an id; refuses null or empty ids. */
    static String id(String id) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("id must not be empty");
        }
        return encode(id);
    }
}
