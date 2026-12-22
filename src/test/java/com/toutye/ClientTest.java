package com.toutye;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.toutye.model.Account;
import com.toutye.model.BatchAnswer;
import com.toutye.model.Contact;
import com.toutye.model.ConversationWithMessages;
import com.toutye.model.File;
import com.toutye.model.Message;
import com.toutye.model.PriceQuote;
import com.toutye.model.WebhookEndpointCreated;
import com.toutye.param.ContactListParams;
import com.toutye.param.ContactUpdateParams;
import com.toutye.param.ConversationGetParams;
import com.toutye.param.FileUploadParams;
import com.toutye.param.MarketingConsent;
import com.toutye.param.MessageListParams;
import com.toutye.param.MessageSendParams;
import com.toutye.param.PriceQuoteParams;
import com.toutye.param.TextContent;
import com.toutye.param.WebhookEndpointCreateParams;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ClientTest {
    static final String MESSAGE = "{\"id\":\"msg_1\",\"conversationId\":null,\"contactId\":\"ct_1\",\"from\":\"num_1\",\"to\":\"+2250700000000\","
        + "\"direction\":\"out\",\"type\":\"text\",\"content\":{\"body\":\"hi\"},\"status\":\"queued\",\"error\":null,\"category\":null,"
        + "\"priceMicros\":null,\"source\":\"api\",\"clientRef\":null,\"scheduledAt\":null,\"sentAt\":null,\"deliveredAt\":null,"
        + "\"readAt\":null,\"failedAt\":null,\"erasedAt\":null,\"createdAt\":\"2026-12-09T10:00:00.123Z\",\"brandNew\":{\"x\":1}}";

    private final FakeTransport t = new FakeTransport();
    private final List<Duration> waits = new ArrayList<>();
    private final Toutye client = t.client(waits);

    @Test
    void missingKeyFailsAtConstruction() {
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> Toutye.builder().env(k -> null).build());
        assertTrue(e.getMessage().contains("TOUTYE_API_KEY"));
        assertThrows(IllegalStateException.class, () -> Toutye.builder().apiKey("  ").env(k -> null).build());
    }

    @Test
    void keyFromEnvironmentAndDefaults() {
        Toutye c = Toutye.builder().env(k -> "TOUTYE_API_KEY".equals(k) ? "tt_env" : null).httpTransport(t).build();
        assertEquals("https://api.toutye.com", c.getBaseUrl());
        assertEquals(Duration.ofSeconds(30), c.getTimeout());
        assertEquals(2, c.getMaxRetries());
        t.reply(200, "{\"id\":\"acc_1\",\"keyMode\":\"test\",\"createdAt\":\"2026-01-01T00:00:00Z\"}");
        c.account().get();
        assertEquals("Bearer tt_env", t.last().header("authorization"));
    }

    @Test
    void headersOnEveryRequest() {
        t.reply(200, "{\"id\":\"acc_1\",\"name\":\"Acme\",\"keyMode\":\"live\",\"createdAt\":\"2026-01-01T00:00:00Z\"}");
        Account a = client.account().get();
        assertEquals("acc_1", a.getId());
        assertEquals("live", a.getKeyMode());
        HttpTransport.Request r = t.last();
        assertEquals("GET", r.getMethod());
        assertEquals("https://api.example.test/v1/account", r.getUri().toString());
        assertEquals("Bearer tt_test_123", r.header("Authorization"));
        assertEquals("toutye-java/" + Toutye.VERSION, r.header("User-Agent"));
        assertEquals("application/json", r.header("Accept"));
        assertNull(r.header("Content-Type"));
        assertNull(r.getBody());
        assertEquals(Duration.ofSeconds(30), r.getTimeout());
    }

    @Test
    void sendBuildsCamelCaseBodyWithoutNulls() {
        t.reply(202, MESSAGE);
        Instant at = OffsetDateTime.of(2026, 12, 24, 9, 30, 0, 0, ZoneOffset.ofHours(1)).toInstant();
        Message m = client.messages().send(MessageSendParams.builder().to("+2250700000000").type("text")
            .text(TextContent.of("hi")).scheduledAt(at).clientRef("order-7").build());
        assertEquals("msg_1", m.getId());
        assertEquals("hi", m.getContent().get("body"));
        assertEquals(Instant.parse("2026-12-09T10:00:00.123Z"), m.getCreatedAt());
        assertNull(m.getPriceMicros());
        assertEquals("POST", t.last().getMethod());
        assertEquals("application/json", t.last().header("Content-Type"));
        assertEquals("{\"to\":\"+2250700000000\",\"type\":\"text\",\"text\":{\"body\":\"hi\"},"
            + "\"scheduledAt\":\"2026-12-24T08:30:00Z\",\"clientRef\":\"order-7\"}", t.lastBody());
    }

    @Test
    void sendIdempotencyKeyOrder() {
        MessageSendParams p = MessageSendParams.builder().to("+1").type("text").text(TextContent.of("x")).build();
        t.reply(202, MESSAGE).reply(202, MESSAGE).reply(202, MESSAGE);
        client.messages().send(p);
        String generated = t.last().header("Idempotency-Key");
        assertTrue(generated.matches("[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}"), generated);
        client.messages().send(p.toBuilder().idempotencyKey("body-key").build());
        assertEquals("body-key", t.last().header("Idempotency-Key"));
        client.messages().send(p.toBuilder().idempotencyKey("body-key").build(), RequestOptions.idempotencyKey("opt-key"));
        assertEquals("opt-key", t.last().header("Idempotency-Key"));
        assertTrue(t.lastBody().contains("\"idempotencyKey\":\"opt-key\""), t.lastBody());
    }

    @Test
    void newCallsAndFields() {
        t.reply(200, "{\"id\":\"k\",\"status\":\"cancelled\",\"stopReason\":null}");
        assertEquals("cancelled", client.campaigns().cancel("k").getStatus());
        assertEquals("POST https://api.example.test/v1/campaigns/k/cancel", t.last().getMethod() + " " + t.last().getUri());
        t.reply(200, "{\"data\":[{\"id\":\"c\",\"phone\":null,\"username\":\"awa\",\"erasedAt\":\"2026-12-09T10:00:00Z\"}],\"hasMore\":false}");
        Contact c = client.contacts().list(ContactListParams.builder().erased(true).build()).getData().get(0);
        assertEquals("https://api.example.test/v1/contacts?erased=true", t.last().getUri().toString());
        assertNull(c.getPhone());
        assertEquals(Instant.parse("2026-12-09T10:00:00Z"), c.getErasedAt());
        t.reply(200, "{\"id\":\"w\",\"deleted\":true,\"eventsNotSent\":3}");
        assertEquals(3, client.webhookEndpoints().delete("w").getEventsNotSent());
        Map<String, String> fields = new LinkedHashMap<>();
        fields.put("city", "Man");
        fields.put("shoe", null);
        t.reply(200, "{\"id\":\"c\"}");
        client.contacts().update("c", ContactUpdateParams.builder().fields(fields).build());
        assertEquals("{\"fields\":{\"city\":\"Man\",\"shoe\":null}}", t.lastBody());
        t.reply(202, MESSAGE);
        client.messages().send(MessageSendParams.builder().type("text")
            .consent(MarketingConsent.builder().note("at the counter").at(Instant.parse("2026-12-01T08:00:00Z")).build()).build());
        assertEquals("{\"type\":\"text\",\"consent\":{\"note\":\"at the counter\",\"at\":\"2026-12-01T08:00:00Z\"}}", t.lastBody());
    }

    @Test
    void queryOmitsUnsetAndSendsTimesAsZ() {
        t.reply(200, "{\"data\":[]}");
        client.messages().list(MessageListParams.builder().limit(5)
            .since(OffsetDateTime.of(2026, 12, 1, 3, 0, 0, 0, ZoneOffset.ofHours(-5)).toInstant())
            .clientRef("a b&c").build());
        assertEquals("https://api.example.test/v1/messages?limit=5&clientRef=a%20b%26c&since=2026-12-01T08%3A00%3A00Z",
            t.last().getUri().toString());
        t.reply(200, "{\"data\":[]}");
        client.messages().list();
        assertEquals("https://api.example.test/v1/messages", t.last().getUri().toString());
    }

    @Test
    void pathParamsAreEscaped() {
        t.reply(200, MESSAGE);
        client.messages().get("msg/1 x");
        assertEquals("https://api.example.test/v1/messages/msg%2F1%20x", t.last().getUri().toString());
        assertThrows(IllegalArgumentException.class, () -> client.messages().get(""));
    }

    @Test
    void pricingQuoteBoolean() {
        String q = "{\"currency\":\"XOF\",\"country\":\"CI\",\"market\":null,\"category\":\"service\",\"free\":true,\"priceMicros\":0}";
        t.reply(200, q).reply(200, q).reply(200, q);
        PriceQuote pq = client.pricing().quote(PriceQuoteParams.builder().to("+225").category("service").build());
        assertTrue(pq.isFree());
        assertEquals("https://api.example.test/v1/pricing/quote?to=%2B225&category=service", t.last().getUri().toString());
        client.pricing().quote(PriceQuoteParams.builder().to("+225").category("service").inServiceWindow(true).build());
        assertTrue(t.last().getUri().toString().endsWith("&inServiceWindow=true"));
        client.pricing().quote(PriceQuoteParams.builder().to("+225").category("service").inServiceWindow(false).numberId("n1").build());
        assertTrue(t.last().getUri().toString().endsWith("&inServiceWindow=false&numberId=n1"));
    }

    @Test
    void fileUploadSendsRawBytes() {
        t.reply(201, "{\"id\":\"file_1\",\"name\":\"a.pdf\",\"mime\":\"application/pdf\",\"size\":3,\"scan\":\"clean\"}");
        File f = client.files().upload(FileUploadParams.builder().name("a b.pdf").contentType("application/pdf")
            .bytes("%PD".getBytes(StandardCharsets.US_ASCII)).build());
        assertEquals(3L, f.getSize());
        assertEquals("https://api.example.test/v1/files?name=a%20b.pdf", t.last().getUri().toString());
        assertEquals("application/pdf", t.last().header("Content-Type"));
        assertEquals("%PD", t.lastBody());
        t.reply(201, "{\"id\":\"file_2\",\"name\":\"x\",\"mime\":\"application/octet-stream\",\"size\":0,\"scan\":\"clean\"}");
        client.files().upload(FileUploadParams.builder().name("x").build());
        assertEquals("application/octet-stream", t.last().header("Content-Type"));
        t.reply(201, "{\"id\":\"file_3\"}");
        client.files().upload(FileUploadParams.builder().name("photo.JPG").build());
        assertEquals("image/jpeg", t.last().header("Content-Type"));
    }

    @Test
    void patchAndBodilessPost() {
        t.reply(200, "{\"id\":\"ct_1\",\"phone\":\"+1\",\"fields\":{},\"tags\":[\"vip\"],\"consent\":\"none\",\"optedOut\":false,"
            + "\"restricted\":false,\"createdAt\":\"2026-01-01T00:00:00Z\",\"updatedAt\":\"2026-01-01T00:00:00Z\"}");
        client.contacts().update("ct_1", ContactUpdateParams.builder().tags("vip").build());
        assertEquals("PATCH", t.last().getMethod());
        assertEquals("{\"tags\":[\"vip\"]}", t.lastBody());
        t.reply(200, MESSAGE);
        client.messages().cancel("msg_1");
        assertEquals("https://api.example.test/v1/messages/msg_1/cancel", t.last().getUri().toString());
        assertNull(t.last().getBody());
        assertNull(t.last().header("Content-Type"));
        assertNull(t.last().header("Idempotency-Key"));
    }

    @Test
    void conversationGetWithMessages() {
        t.reply(200, "{\"id\":\"cv_1\",\"numberId\":\"n\",\"contactId\":\"c\",\"contact\":{\"phone\":\"+1\",\"name\":null},"
            + "\"status\":\"open\",\"handler\":\"human\",\"priority\":\"normal\",\"tags\":[],\"createdAt\":\"2026-01-01T00:00:00+01:00\","
            + "\"messages\":[" + MESSAGE + "]}");
        ConversationWithMessages c = client.conversations().get("cv_1", ConversationGetParams.builder().limit(10).build());
        assertEquals("https://api.example.test/v1/conversations/cv_1?limit=10", t.last().getUri().toString());
        assertEquals("+1", c.getContact().getPhone());
        assertEquals(Instant.parse("2025-12-31T23:00:00Z"), c.getCreatedAt());
        assertEquals(1, c.getMessages().size());
    }

    @Test
    void webhookEndpointCreatedCarriesSecret() {
        t.reply(201, "{\"id\":\"we_1\",\"accountId\":\"a\",\"url\":\"https://x\",\"events\":[\"*\"],\"status\":\"active\","
            + "\"previousValidUntil\":null,\"failingSince\":null,\"createdAt\":\"2026-01-01T00:00:00Z\",\"secret\":\"whsec_1\",\"verified\":true}");
        WebhookEndpointCreated w = client.webhookEndpoints().create(WebhookEndpointCreateParams.builder().url("https://x").events("*").build());
        assertEquals("whsec_1", w.getSecret());
        assertTrue(w.isVerified());
        assertNull(w.getProblem());
        assertEquals("{\"url\":\"https://x\",\"events\":[\"*\"]}", t.lastBody());
    }

    @Test
    void batchResultsParse() {
        t.reply(200, "{\"accepted\":1,\"refused\":1,\"results\":[{\"index\":0,\"ok\":true,\"message\":" + MESSAGE + "},"
            + "{\"index\":1,\"ok\":false,\"error\":{\"code\":\"invalid_phone\",\"message\":\"Bad phone\",\"field\":\"to\"}}]}");
        BatchAnswer a = client.messages().sendBatch(com.toutye.param.MessageSendBatchParams.builder()
            .messages(MessageSendParams.builder().to("+1").type("text").text(TextContent.of("a")).build()).build());
        assertEquals(1, a.getAccepted());
        assertTrue(a.getResults().get(0).isOk());
        assertNotNull(a.getResults().get(0).getMessage());
        assertFalse(a.getResults().get(1).isOk());
        assertNull(a.getResults().get(1).getMessage());
        assertEquals("to", a.getResults().get(1).getError().getField());
    }
}
