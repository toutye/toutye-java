package com.toutye;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.toutye.event.EventTypes;
import com.toutye.event.MessageDeliveredEvent;
import com.toutye.event.MessageFailedEvent;
import com.toutye.event.UnknownEvent;
import com.toutye.event.WebhookEvent;
import com.toutye.event.WebhookTestEvent;
import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

class WebhookTest {
    private static final String SECRET = "whsec_test";
    private static final long NOW = 1_765_270_000L;
    private static final WebhookOptions AT_NOW = WebhookOptions.builder()
        .clock(Clock.fixed(Instant.ofEpochSecond(NOW), ZoneOffset.UTC)).build();
    private static final byte[] DELIVERED = ("{\"id\":\"ev_1\",\"type\":\"message.delivered\",\"created\":\"2026-12-09T10:00:00.000Z\","
        + "\"data\":{\"messageId\":\"msg_1\",\"conversationId\":null,\"to\":\"+1\",\"campaignId\":null,\"at\":\"2026-12-09T10:00:00Z\"},\"extra\":1}")
        .getBytes(StandardCharsets.UTF_8);

    private static Map<String, String> headers(long ts, String sig) {
        Map<String, String> h = new HashMap<>();
        h.put("toutye-timestamp", Long.toString(ts));
        h.put("TOUTYE-SIGNATURE", sig);
        return h;
    }

    @Test
    void acceptsAGoodSignature() {
        String sig = "v1=" + Webhook.sign(SECRET, NOW, DELIVERED);
        WebhookEvent e = Webhook.verify(DELIVERED, headers(NOW, sig), SECRET, AT_NOW);
        MessageDeliveredEvent d = assertInstanceOf(MessageDeliveredEvent.class, e);
        assertEquals("ev_1", d.getId());
        assertEquals("message.delivered", d.getType());
        assertEquals(Instant.parse("2026-12-09T10:00:00Z"), d.getCreated());
        assertEquals("msg_1", d.getData().getMessageId());
        assertEquals(Instant.parse("2026-12-09T10:00:00Z"), d.getData().getAt());
        assertNull(d.getData().getConversationId());
    }

    @Test
    void knownSignatureVector() {
        // HMAC-SHA256(key "secret", "1700000000.{}"), computed independently
        assertEquals("b8569b78799ff9e3cbff0fc2d63a33a2b57f3282abd07c37ae5e8e7d79a5f163",
            Webhook.sign("secret", 1_700_000_000L, "{}".getBytes(StandardCharsets.UTF_8)));
    }

    @Test
    void refusesAWrongSignature() {
        String sig = "v1=" + Webhook.sign("other", NOW, DELIVERED);
        SignatureException e = assertThrows(SignatureException.class, () -> Webhook.verify(DELIVERED, headers(NOW, sig), SECRET, AT_NOW));
        assertEquals("invalid_signature", e.getCode());
        assertEquals(0, e.getStatus());
        byte[] tampered = new String(DELIVERED, StandardCharsets.UTF_8).replace("msg_1", "msg_2").getBytes(StandardCharsets.UTF_8);
        String good = "v1=" + Webhook.sign(SECRET, NOW, DELIVERED);
        assertThrows(SignatureException.class, () -> Webhook.verify(tampered, headers(NOW, good), SECRET, AT_NOW));
        assertThrows(SignatureException.class, () -> Webhook.verify(DELIVERED, headers(NOW, "v0=" + good.substring(3)), SECRET, AT_NOW));
    }

    @Test
    void refusesAnOldOrFutureTimestamp() {
        long old = NOW - 301;
        String sig = "v1=" + Webhook.sign(SECRET, old, DELIVERED);
        SignatureException e = assertThrows(SignatureException.class, () -> Webhook.verify(DELIVERED, headers(old, sig), SECRET, AT_NOW));
        assertTrue(e.getMessage().contains("tolerance"));
        long future = NOW + 301;
        String fsig = "v1=" + Webhook.sign(SECRET, future, DELIVERED);
        assertThrows(SignatureException.class, () -> Webhook.verify(DELIVERED, headers(future, fsig), SECRET, AT_NOW));
        long edge = NOW - 300;
        Webhook.verify(DELIVERED, headers(edge, "v1=" + Webhook.sign(SECRET, edge, DELIVERED)), SECRET, AT_NOW);
        WebhookOptions wide = WebhookOptions.builder().clock(AT_NOW.getClock()).tolerance(Duration.ofMinutes(10)).build();
        Webhook.verify(DELIVERED, headers(old, sig), SECRET, wide);
    }

    @Test
    void acceptsAnyOfRotatedSignatures() {
        String sig = "v1=" + Webhook.sign("old_secret", NOW, DELIVERED) + ", v1=" + Webhook.sign(SECRET, NOW, DELIVERED);
        assertInstanceOf(MessageDeliveredEvent.class, Webhook.verify(DELIVERED, headers(NOW, sig), SECRET, AT_NOW));
        assertInstanceOf(MessageDeliveredEvent.class, Webhook.verify(DELIVERED, headers(NOW, sig), "old_secret", AT_NOW));
    }

    @Test
    void refusesMissingOrBadHeaders() {
        String sig = "v1=" + Webhook.sign(SECRET, NOW, DELIVERED);
        Map<String, String> noTs = new HashMap<>();
        noTs.put("Toutye-Signature", sig);
        assertThrows(SignatureException.class, () -> Webhook.verify(DELIVERED, noTs, SECRET, AT_NOW));
        Map<String, String> noSig = new HashMap<>();
        noSig.put("Toutye-Timestamp", Long.toString(NOW));
        assertThrows(SignatureException.class, () -> Webhook.verify(DELIVERED, noSig, SECRET, AT_NOW));
        assertThrows(SignatureException.class, () -> Webhook.verify(DELIVERED, " ", sig, SECRET, AT_NOW));
        SignatureException e = assertThrows(SignatureException.class, () -> Webhook.verify(DELIVERED, "12a", sig, SECRET, AT_NOW));
        assertTrue(e.getMessage().contains("integer"));
    }

    @Test
    void twoHeaderOverload() {
        String sig = "v1=" + Webhook.sign(SECRET, NOW, DELIVERED);
        assertInstanceOf(MessageDeliveredEvent.class, Webhook.verify(DELIVERED, Long.toString(NOW), sig, SECRET, AT_NOW));
        long now = Instant.now().getEpochSecond();
        Webhook.verify(DELIVERED, Long.toString(now), "v1=" + Webhook.sign(SECRET, now, DELIVERED), SECRET);
    }

    @Test
    void webhookTestIsTyped() {
        byte[] body = "{\"id\":\"ev_w\",\"type\":\"webhook.test\",\"created\":\"2026-12-09T10:00:00Z\",\"data\":{\"message\":\"hello\"}}"
            .getBytes(StandardCharsets.UTF_8);
        WebhookTestEvent w = assertInstanceOf(WebhookTestEvent.class,
            Webhook.verify(body, headers(NOW, "v1=" + Webhook.sign(SECRET, NOW, body)), SECRET, AT_NOW));
        assertEquals("hello", w.getData().getMessage());
    }

    @Test
    void unknownTypeIsNotAnError() {
        byte[] body = "{\"id\":\"ev_t\",\"type\":\"brand.new_thing\",\"created\":\"2026-12-09T10:00:00Z\",\"data\":{\"hello\":\"world\",\"n\":2}}"
            .getBytes(StandardCharsets.UTF_8);
        WebhookEvent e = Webhook.verify(body, headers(NOW, "v1=" + Webhook.sign(SECRET, NOW, body)), SECRET, AT_NOW);
        UnknownEvent u = assertInstanceOf(UnknownEvent.class, e);
        assertEquals("ev_t", u.getId());
        assertEquals("brand.new_thing", u.getType());
        assertEquals(Instant.parse("2026-12-09T10:00:00Z"), u.getCreated());
        assertEquals("world", u.getData().get("hello"));
    }

    @Test
    void invalidJsonAfterGoodSignature() {
        byte[] body = "not json".getBytes(StandardCharsets.UTF_8);
        ToutyeException e = assertThrows(ToutyeException.class,
            () -> Webhook.verify(body, headers(NOW, "v1=" + Webhook.sign(SECRET, NOW, body)), SECRET, AT_NOW));
        assertSame(ToutyeException.class, e.getClass());
        assertEquals("invalid_payload", e.getCode());
    }

    @Test
    void everyKnownTypeParses() {
        assertEquals(19, EventTypes.all().size());
        byte[] body = ("{\"id\":\"ev_f\",\"type\":\"message.failed\",\"created\":\"2026-12-09T10:00:00Z\",\"data\":{\"messageId\":\"m\","
            + "\"at\":\"2026-12-09T10:00:00Z\",\"error\":{\"code\":\"131026\",\"message\":\"Undeliverable\"}}}").getBytes(StandardCharsets.UTF_8);
        MessageFailedEvent f = assertInstanceOf(MessageFailedEvent.class,
            Webhook.verify(body, headers(NOW, "v1=" + Webhook.sign(SECRET, NOW, body)), SECRET, AT_NOW));
        assertEquals("131026", f.getData().getError().getCode());
        byte[] number = new String(body, StandardCharsets.UTF_8).replace("\"131026\"", "131026").replace("\"data\"", "\"livemode\":true,\"data\"").getBytes(StandardCharsets.UTF_8);
        f = assertInstanceOf(MessageFailedEvent.class, Webhook.verify(number, headers(NOW, "v1=" + Webhook.sign(SECRET, NOW, number)), SECRET, AT_NOW));
        assertEquals("131026", f.getData().getError().getCode());
        assertTrue(f.isLivemode());
        for (Map.Entry<String, Class<? extends WebhookEvent>> en : EventTypes.all().entrySet()) {
            byte[] b = ("{\"id\":\"e\",\"type\":\"" + en.getKey() + "\",\"created\":\"2026-12-09T10:00:00Z\",\"data\":{}}")
                .getBytes(StandardCharsets.UTF_8);
            WebhookEvent ev = Webhook.verify(b, headers(NOW, "v1=" + Webhook.sign(SECRET, NOW, b)), SECRET, AT_NOW);
            assertSame(en.getValue(), ev.getClass());
            assertEquals(en.getKey(), ev.getType());
        }
    }
}
