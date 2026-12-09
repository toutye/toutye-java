package com.toutye;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.JsonNode;
import com.toutye.param.ContactCreateParams;
import com.toutye.param.ContactUpdateParams;
import com.toutye.param.MessageSendBatchParams;
import com.toutye.param.MessageSendParams;
import com.toutye.param.TextContent;
import java.net.ConnectException;
import java.time.Duration;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class RetryTest {
    private static final String ACCOUNT = "{\"id\":\"acc_1\",\"keyMode\":\"test\",\"createdAt\":\"2026-01-01T00:00:00Z\"}";
    private static final String CONTACT = "{\"id\":\"ct_1\",\"phone\":\"+1\",\"fields\":{},\"tags\":[],\"consent\":\"none\",\"optedOut\":false,"
        + "\"restricted\":false,\"createdAt\":\"2026-01-01T00:00:00Z\",\"updatedAt\":\"2026-01-01T00:00:00Z\"}";
    private static final String BOOM = "{\"error\":{\"code\":\"server_error\",\"message\":\"Oops\"}}";
    private static final String SLOW = "{\"error\":{\"code\":\"rate_limited\",\"message\":\"Slow\"}}";

    private final FakeTransport t = new FakeTransport();
    private final List<Duration> waits = new ArrayList<>();
    private final Toutye client = t.client(waits);

    @Test
    void getRetriesServerErrorsThenSucceeds() {
        t.reply(500, BOOM).reply(503, BOOM).reply(200, ACCOUNT);
        assertEquals("acc_1", client.account().get().getId());
        assertEquals(3, t.requests.size());
        assertEquals(Arrays.asList(Duration.ofMillis(500), Duration.ofMillis(1000)), waits);
    }

    @Test
    void givesUpAfterMaxRetriesWithLastError() {
        t.reply(500, BOOM).reply(500, BOOM).reply(502, BOOM);
        ServerException e = assertThrows(ServerException.class, () -> client.account().get());
        assertEquals(502, e.getStatus());
        assertEquals(3, t.requests.size());
    }

    @Test
    void maxRetriesZeroMeansOneAttempt() {
        Toutye c = Toutye.builder().apiKey("k").httpTransport(t).maxRetries(0).sleeper(waits::add).build();
        t.reply(500, BOOM);
        assertThrows(ServerException.class, () -> c.account().get());
        assertEquals(1, t.requests.size());
    }

    @Test
    void connectionErrorsAreRetriedForGet() {
        t.fail(new ConnectException("refused")).reply(200, ACCOUNT);
        assertEquals("acc_1", client.account().get().getId());
        assertEquals(2, t.requests.size());
    }

    @Test
    void deleteIsRetried() {
        t.reply(429, SLOW).reply(200, "{\"id\":\"tpl_1\",\"deleted\":true}");
        assertTrue(client.templates().delete("tpl_1").isDeleted());
        assertEquals(2, t.requests.size());
    }

    @Test
    void plainPostIsNeverRetried() {
        t.reply(500, BOOM);
        assertThrows(ServerException.class, () -> client.contacts().create(ContactCreateParams.builder().phone("+1").build()));
        assertEquals(1, t.requests.size());
        t.fail(new ConnectException("refused"));
        assertThrows(ConnectionException.class, () -> client.contacts().create(ContactCreateParams.builder().phone("+1").build()));
        assertEquals(2, t.requests.size());
        assertTrue(waits.isEmpty());
    }

    @Test
    void postWithIdempotencyKeyIsRetried() {
        t.reply(503, BOOM).reply(201, CONTACT);
        client.contacts().create(ContactCreateParams.builder().phone("+1").build(), RequestOptions.idempotencyKey("ik-1"));
        assertEquals(2, t.requests.size());
        assertEquals("ik-1", t.requests.get(0).header("Idempotency-Key"));
        assertEquals("ik-1", t.requests.get(1).header("Idempotency-Key"));
    }

    @Test
    void patchIsNeverRetriedEvenWithKey() {
        t.reply(503, BOOM);
        assertThrows(ServerException.class, () -> client.contacts().update("ct_1", ContactUpdateParams.builder().name("A").build()));
        assertEquals(1, t.requests.size());
    }

    @Test
    void sendIsAlwaysRetrySafeWithTheSameKey() {
        t.reply(500, BOOM).reply(202, ClientTest.MESSAGE);
        client.messages().send(MessageSendParams.builder().to("+1").type("text").text(TextContent.of("x")).build());
        assertEquals(2, t.requests.size());
        String k = t.requests.get(0).header("Idempotency-Key");
        assertNotNull(k);
        assertEquals(k, t.requests.get(1).header("Idempotency-Key"));
    }

    @Test
    void clientErrorsAreNotRetried() {
        t.reply(400, "{\"error\":{\"code\":\"invalid_request\",\"message\":\"Bad\"}}");
        assertInstanceOf(ValidationException.class, assertThrows(ToutyeException.class, () -> client.account().get()));
        assertEquals(1, t.requests.size());
    }

    @Test
    void retryAfterSecondsIsHonouredAndCapped() {
        t.reply(429, SLOW, "Retry-After", "7").reply(429, SLOW, "Retry-After", "600").reply(200, ACCOUNT);
        client.account().get();
        assertEquals(Arrays.asList(Duration.ofSeconds(7), Duration.ofSeconds(60)), waits);
    }

    @Test
    void retryAfterHttpDate() {
        String date = DateTimeFormatter.RFC_1123_DATE_TIME.format(ZonedDateTime.now(ZoneOffset.UTC).plusSeconds(30));
        t.reply(503, BOOM, "Retry-After", date).reply(200, ACCOUNT);
        client.account().get();
        assertEquals(1, waits.size());
        long s = waits.get(0).getSeconds();
        assertTrue(s >= 28 && s <= 30, "wait " + s);
    }

    @Test
    void backoffGrowsWithJitterAndCap() {
        Requester low = new Requester("k", "u", Duration.ofSeconds(1), 9, t, d -> { }, () -> 0.0);
        Requester high = new Requester("k", "u", Duration.ofSeconds(1), 9, t, d -> { }, () -> 1.0);
        assertEquals(Duration.ofMillis(375), low.delay(1, null));
        assertEquals(Duration.ofMillis(500), high.delay(1, null));
        assertEquals(Duration.ofMillis(2000), high.delay(3, null));
        assertEquals(Duration.ofMillis(8000), high.delay(5, null));
        assertEquals(Duration.ofMillis(8000), high.delay(9, null));
        assertEquals(Duration.ofMillis(6000), low.delay(9, null));
    }

    @Test
    void batchFillsKeysWithoutTouchingTheCaller() throws Exception {
        MessageSendParams keyed = MessageSendParams.builder().to("+1").type("text").text(TextContent.of("a")).idempotencyKey("mine").build();
        MessageSendParams bare = MessageSendParams.builder().to("+2").type("text").text(TextContent.of("b")).build();
        MessageSendBatchParams batch = MessageSendBatchParams.builder().messages(keyed, bare).build();
        t.reply(503, BOOM).reply(200, "{\"accepted\":2,\"refused\":0,\"results\":[]}");
        client.messages().sendBatch(batch);
        assertNull(bare.getIdempotencyKey());
        assertEquals(2, t.requests.size());
        String header = t.requests.get(0).header("Idempotency-Key");
        assertNotNull(header);
        assertEquals(header, t.requests.get(1).header("Idempotency-Key"));
        JsonNode first = Json.MAPPER.readTree(t.requests.get(0).getBody()).get("messages");
        JsonNode second = Json.MAPPER.readTree(t.requests.get(1).getBody()).get("messages");
        assertEquals("mine", first.get(0).get("idempotencyKey").asText());
        String filled = first.get(1).get("idempotencyKey").asText();
        assertTrue(filled.length() == 36);
        assertEquals(first, second);
        Set<String> keys = new HashSet<>(Arrays.asList(header, filled, "mine"));
        assertEquals(3, keys.size());
        t.reply(200, "{\"accepted\":0,\"refused\":0,\"results\":[]}");
        client.messages().sendBatch(batch, RequestOptions.idempotencyKey("batch-key"));
        assertEquals("batch-key", t.last().header("Idempotency-Key"));
    }

    @Test
    void interruptedSleepStopsRetrying() {
        Toutye c = Toutye.builder().apiKey("k").httpTransport(t).sleeper(d -> {
            throw new InterruptedException();
        }).build();
        t.reply(500, BOOM);
        assertThrows(ServerException.class, () -> c.account().get());
        assertTrue(Thread.interrupted());
        assertEquals(1, t.requests.size());
    }
}
