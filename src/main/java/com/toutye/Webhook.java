package com.toutye;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.toutye.event.EventTypes;
import com.toutye.event.UnknownEvent;
import com.toutye.event.WebhookEvent;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/**
 * Checks the signature of a webhook delivery and reads its event.
 *
 * <pre>{@code
 * WebhookEvent event = Webhook.verify(rawBody, headers, secret);
 * if (event instanceof MessageDeliveredEvent) { ... }
 * }</pre>
 */
public final class Webhook {
    /** The header carrying the Unix time in seconds. */
    public static final String TIMESTAMP_HEADER = "Toutye-Timestamp";
    /** The header carrying the signatures. */
    public static final String SIGNATURE_HEADER = "Toutye-Signature";

    private static final char[] HEX = "0123456789abcdef".toCharArray();

    private Webhook() {
    }

    /**
     * Checks a delivery with the default options (five minutes' tolerance).
     *
     * @param payload the raw request body, exactly as received
     * @param headers the request headers (names in any case)
     * @param secret the endpoint's signing secret
     * @return the event
     * @throws SignatureException when the signature or timestamp is missing, wrong or too old
     * @throws ToutyeException with code {@code invalid_payload} when the signed body is not an event
     */
    public static WebhookEvent verify(byte[] payload, Map<String, String> headers, String secret) {
        return verify(payload, headers, secret, WebhookOptions.defaults());
    }

    /**
     * Checks a delivery.
     *
     * @param payload the raw request body, exactly as received
     * @param headers the request headers (names in any case)
     * @param secret the endpoint's signing secret
     * @param options the options
     * @return the event
     * @throws SignatureException when the signature or timestamp is missing, wrong or too old
     * @throws ToutyeException with code {@code invalid_payload} when the signed body is not an event
     */
    public static WebhookEvent verify(byte[] payload, Map<String, String> headers, String secret, WebhookOptions options) {
        return verify(payload, header(headers, TIMESTAMP_HEADER), header(headers, SIGNATURE_HEADER), secret, options);
    }

    /**
     * Checks a delivery from its two header values, with the default options.
     *
     * @param payload the raw request body, exactly as received
     * @param timestamp the Toutye-Timestamp header
     * @param signature the Toutye-Signature header
     * @param secret the endpoint's signing secret
     * @return the event
     * @throws SignatureException when the signature or timestamp is missing, wrong or too old
     * @throws ToutyeException with code {@code invalid_payload} when the signed body is not an event
     */
    public static WebhookEvent verify(byte[] payload, String timestamp, String signature, String secret) {
        return verify(payload, timestamp, signature, secret, WebhookOptions.defaults());
    }

    /**
     * Checks a delivery from its two header values.
     *
     * @param payload the raw request body, exactly as received
     * @param timestamp the Toutye-Timestamp header
     * @param signature the Toutye-Signature header
     * @param secret the endpoint's signing secret
     * @param options the options
     * @return the event
     * @throws SignatureException when the signature or timestamp is missing, wrong or too old
     * @throws ToutyeException with code {@code invalid_payload} when the signed body is not an event
     */
    public static WebhookEvent verify(byte[] payload, String timestamp, String signature, String secret, WebhookOptions options) {
        WebhookOptions o = options == null ? WebhookOptions.defaults() : options;
        if (timestamp == null || timestamp.trim().isEmpty()) {
            throw new SignatureException("The " + TIMESTAMP_HEADER + " header is missing.");
        }
        if (signature == null || signature.trim().isEmpty()) {
            throw new SignatureException("The " + SIGNATURE_HEADER + " header is missing.");
        }
        if (secret == null || secret.isEmpty()) {
            throw new SignatureException("No signing secret was given.");
        }
        long ts;
        try {
            ts = Long.parseLong(timestamp.trim());
        } catch (NumberFormatException e) {
            throw new SignatureException("The " + TIMESTAMP_HEADER + " header is not an integer.");
        }
        long now = o.getClock().instant().getEpochSecond();
        if (Math.abs(now - ts) > o.getTolerance().getSeconds()) {
            throw new SignatureException("The timestamp is outside the tolerance.");
        }
        byte[] body = payload == null ? new byte[0] : payload;
        byte[] expected = sign(secret, ts, body).getBytes(StandardCharsets.US_ASCII);
        boolean ok = false;
        for (String part : signature.split(",")) {
            String p = part.trim();
            if (p.startsWith("v1=")) {
                ok |= MessageDigest.isEqual(expected, p.substring(3).getBytes(StandardCharsets.UTF_8));
            }
        }
        if (!ok) {
            throw new SignatureException("No signature matches.");
        }
        return parse(body);
    }

    /**
     * The v1 signature of a body: lower-case hex HMAC-SHA256 over {@code "<timestamp>.<body>"}.
     *
     * @param secret the signing secret
     * @param timestamp the Unix time in seconds
     * @param payload the raw body
     * @return the hex signature (without {@code v1=})
     */
    public static String sign(String secret, long timestamp, byte[] payload) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            mac.update((timestamp + ".").getBytes(StandardCharsets.UTF_8));
            byte[] h = mac.doFinal(payload);
            char[] out = new char[h.length * 2];
            for (int i = 0; i < h.length; i++) {
                out[2 * i] = HEX[(h[i] >> 4) & 0xf];
                out[2 * i + 1] = HEX[h[i] & 0xf];
            }
            return new String(out);
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("HmacSHA256 is not available", e);
        }
    }

    private static WebhookEvent parse(byte[] body) {
        try {
            JsonNode node = Json.MAPPER.readTree(body);
            if (node == null || !node.isObject()) {
                throw invalid("The event is not a JSON object.", null);
            }
            String type = node.path("type").asText(null);
            Class<? extends WebhookEvent> cls = type == null ? null : EventTypes.classFor(type);
            if (cls != null) {
                return Json.MAPPER.treeToValue(node, cls);
            }
            JsonNode data = node.get("data");
            Map<String, Object> map = data == null || !data.isObject() ? null
                : Json.MAPPER.convertValue(data, new TypeReference<Map<String, Object>>() { });
            JsonNode created = node.get("created");
            Instant at = created == null || created.isNull() ? null : Json.MAPPER.treeToValue(created, Instant.class);
            return new UnknownEvent(node.path("id").asText(null), type, at, node.path("livemode").asBoolean(), map);
        } catch (IOException | IllegalArgumentException e) {
            throw invalid("The event could not be read: " + e.getMessage(), e);
        }
    }

    private static ToutyeException invalid(String message, Throwable cause) {
        return new ToutyeException(0, "invalid_payload", message, null, null, cause);
    }

    private static String header(Map<String, String> headers, String name) {
        if (headers == null) {
            return null;
        }
        for (Map.Entry<String, String> e : headers.entrySet()) {
            if (e.getKey() != null && e.getKey().equalsIgnoreCase(name)) {
                return e.getValue();
            }
        }
        return null;
    }
}
