package com.toutye;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.net.ConnectException;
import java.net.http.HttpTimeoutException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class ErrorsTest {
    private final FakeTransport t = new FakeTransport();
    private final List<Duration> waits = new ArrayList<>();
    private final Toutye client = Toutye.builder().apiKey("k").httpTransport(t).maxRetries(0).sleeper(waits::add).build();

    private ToutyeException fail(int status, String body, String... headers) {
        t.reply(status, body, headers);
        return assertThrows(ToutyeException.class, () -> client.account().get());
    }

    private static String err(String code, String message, String field) {
        return "{\"error\":{\"code\":\"" + code + "\",\"message\":\"" + message + "\"" + (field == null ? "" : ",\"field\":\"" + field + "\"") + "}}";
    }

    @Test
    void mapsStatusesToTypes() {
        assertInstanceOf(ValidationException.class, fail(400, err("invalid_request", "Bad", "to")));
        assertInstanceOf(ValidationException.class, fail(422, err("invalid_request", "Bad", null)));
        assertInstanceOf(AuthenticationException.class, fail(401, err("unauthorized", "No key", null)));
        assertInstanceOf(PermissionException.class, fail(403, err("forbidden", "No", null)));
        assertInstanceOf(NotFoundException.class, fail(404, err("not_found", "Not found", null)));
        assertInstanceOf(ConflictException.class, fail(409, err("conflict", "Clash", null)));
        assertInstanceOf(RateLimitException.class, fail(429, err("rate_limited", "Slow", null)));
        assertInstanceOf(ServerException.class, fail(500, err("server_error", "Oops", null)));
        assertInstanceOf(ServerException.class, fail(503, err("server_error", "Oops", null)));
        ToutyeException base = fail(402, err("insufficient_funds", "Top up", null));
        assertSame(ToutyeException.class, base.getClass());
        assertEquals(402, base.getStatus());
        assertSame(ToutyeException.class, fail(413, err("too_large", "Big", null)).getClass());
    }

    @Test
    void carriesCodeMessageFieldAndRequestId() {
        ToutyeException e = fail(400, err("invalid_request", "The phone is not valid.", "to"), "x-request-id", "req_42");
        assertEquals(400, e.getStatus());
        assertEquals("invalid_request", e.getCode());
        assertEquals("The phone is not valid.", e.getMessage());
        assertEquals("to", e.getField());
        assertEquals("req_42", e.getRequestId());
        ToutyeException nf = fail(404, err("not_found", "Gone", null), "X-Request-Id", "req_7k2m");
        assertInstanceOf(NotFoundException.class, nf);
        assertEquals("req_7k2m", nf.getRequestId());
        ToutyeException noId = fail(404, err("not_found", "Gone", null));
        assertNull(noId.getRequestId());
        assertNull(noId.getField());
    }

    @Test
    void retryAfterOnRateLimit() {
        RateLimitException e = (RateLimitException) fail(429, err("rate_limited", "Slow", null), "Retry-After", "17");
        assertEquals(Duration.ofSeconds(17), e.getRetryAfter().orElseThrow());
        RateLimitException none = (RateLimitException) fail(429, err("rate_limited", "Slow", null));
        assertFalse(none.getRetryAfter().isPresent());
    }

    @Test
    void nonJsonBodies() {
        ToutyeException e = fail(502, "  <html>Bad gateway</html>\n");
        assertInstanceOf(ServerException.class, e);
        assertEquals("http_error", e.getCode());
        assertEquals("HTTP 502: <html>Bad gateway</html>", e.getMessage());
        ToutyeException empty = fail(404, "");
        assertEquals("http_error", empty.getCode());
        assertEquals("HTTP 404", empty.getMessage());
        String longBody = "x".repeat(300);
        assertEquals("HTTP 400: " + "x".repeat(200), fail(400, longBody).getMessage());
        assertEquals("http_error", fail(400, "{\"error\":\"nope\"}").getCode());
    }

    @Test
    void connectionErrors() {
        t.fail(new ConnectException("Connection refused"));
        ConnectionException e = assertThrows(ConnectionException.class, () -> client.account().get());
        assertEquals(0, e.getStatus());
        assertEquals("connection_error", e.getCode());
        assertTrue(e.getMessage().contains("Connection refused"));
        t.fail(new HttpTimeoutException("timed out"));
        ConnectionException timeout = assertThrows(ConnectionException.class, () -> client.account().get());
        assertEquals("connection_error", timeout.getCode());
    }

    @Test
    void unreadableSuccessBody() {
        t.reply(200, "not json");
        ToutyeException e = assertThrows(ToutyeException.class, () -> client.account().get());
        assertEquals("invalid_response", e.getCode());
    }
}
