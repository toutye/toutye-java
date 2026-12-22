package com.toutye;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.toutye.model.Event;
import com.toutye.model.Message;
import com.toutye.model.MessageList;
import com.toutye.param.ContactListParams;
import com.toutye.param.EventListParams;
import com.toutye.param.MessageListParams;
import com.toutye.param.TemplateListParams;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;

class PagingTest {
    private final FakeTransport t = new FakeTransport();
    private final List<Duration> waits = new ArrayList<>();
    private final Toutye client = t.client(waits);

    private static String msg(String id, String createdAt) {
        return "{\"id\":\"" + id + "\",\"from\":\"n\",\"direction\":\"out\",\"type\":\"text\",\"status\":\"sent\",\"source\":\"api\","
            + "\"createdAt\":\"" + createdAt + "\"}";
    }

    private static String page(boolean hasMore, String... items) {
        return "{\"data\":[" + String.join(",", items) + "],\"hasMore\":" + hasMore + "}";
    }

    @Test
    void listCarriesHasMore() {
        t.reply(200, page(true, msg("m1", "2026-12-09T10:00:03Z")));
        MessageList l = client.messages().list();
        assertTrue(l.hasMore());
        assertEquals(1, l.getData().size());
    }

    @Test
    void followsHasMoreWithBeforeAndBeforeId() {
        t.reply(200, page(true, msg("m1", "2026-12-09T10:00:03Z"), msg("m2", "2026-12-09T10:00:02Z")))
            .reply(200, page(true, msg("m3", "2026-12-09T10:00:02Z"), msg("m4", "2026-12-09T10:00:01Z")))
            .reply(200, page(false, msg("m5", "2026-12-09T10:00:00Z")));
        List<String> ids = new ArrayList<>();
        for (Message m : client.messages().listAutoPaging(MessageListParams.builder().limit(2).status("sent").build())) {
            ids.add(m.getId());
        }
        assertEquals(List.of("m1", "m2", "m3", "m4", "m5"), ids);
        assertEquals(3, t.requests.size());
        assertEquals("https://api.example.test/v1/messages?limit=2&status=sent", t.requests.get(0).getUri().toString());
        assertEquals("https://api.example.test/v1/messages?limit=2&status=sent&before=2026-12-09T10%3A00%3A02Z&beforeId=m2",
            t.requests.get(1).getUri().toString());
        assertEquals("https://api.example.test/v1/messages?limit=2&status=sent&before=2026-12-09T10%3A00%3A01Z&beforeId=m4",
            t.requests.get(2).getUri().toString());
    }

    @Test
    void shortPageWithHasMoreContinuesAndHasMoreFalseStops() {
        // The caller asks for 500; the server caps pages at 2 but says there is more.
        t.reply(200, page(true, msg("m1", "2026-12-09T10:00:03Z"), msg("m2", "2026-12-09T10:00:02Z")))
            .reply(200, page(false, msg("m3", "2026-12-09T10:00:01Z"), msg("m4", "2026-12-09T10:00:00Z")));
        List<Message> all = client.messages().listAutoPaging(MessageListParams.builder().limit(500).build()).stream()
            .collect(Collectors.toList());
        assertEquals(4, all.size());
        assertEquals(2, t.requests.size());
        assertEquals("https://api.example.test/v1/messages?limit=500&before=2026-12-09T10%3A00%3A02Z&beforeId=m2",
            t.requests.get(1).getUri().toString());
    }

    @Test
    void templatesAndCampaignsArePagedAndNumbersAreOneCall() {
        String a = "{\"id\":\"a\",\"createdAt\":\"2026-12-09T10:00:00Z\"}";
        t.reply(200, page(true, a)).reply(200, page(false, a.replace("\"a\"", "\"b\""))).reply(200, page(true, a)).reply(200, page(false, a.replace("\"a\"", "\"b\"")))
            .reply(200, "{\"data\":[{\"id\":\"n1\"},{\"id\":\"n2\"}]}");
        assertEquals(2, client.templates().listAutoPaging(TemplateListParams.builder().status("approved").build()).stream().count());
        assertEquals(2, client.campaigns().listAutoPaging().stream().count());
        assertEquals(2, client.numbers().listAutoPaging().stream().count());
        assertEquals("https://api.example.test/v1/templates?status=approved&before=2026-12-09T10%3A00%3A00Z&beforeId=a", t.requests.get(1).getUri().toString());
        assertEquals("https://api.example.test/v1/campaigns?before=2026-12-09T10%3A00%3A00Z&beforeId=a", t.requests.get(3).getUri().toString());
        assertEquals(5, t.requests.size());
    }

    @Test
    void emptyPageStopsEvenIfHasMore() {
        t.reply(200, page(true, msg("m1", "2026-12-09T10:00:03Z")))
            .reply(200, page(true));
        assertEquals(1, client.messages().listAutoPaging().stream().count());
        assertEquals(2, t.requests.size());
    }

    @Test
    void callersCursorStartsTheWalk() {
        t.reply(200, page(false));
        assertFalse(client.contacts().listAutoPaging(ContactListParams.builder().before(Instant.parse("2026-12-01T00:00:00Z"))
            .beforeId("ct_9").build()).iterator().hasNext());
        assertEquals("https://api.example.test/v1/contacts?before=2026-12-01T00%3A00%3A00Z&beforeId=ct_9",
            t.last().getUri().toString());
    }

    @Test
    void stopsWhenCursorDoesNotMove() {
        t.reply(200, page(true, msg("m1", "2026-12-09T10:00:00Z")))
            .reply(200, page(true, msg("m1", "2026-12-09T10:00:00Z")));
        assertEquals(2, client.messages().listAutoPaging().stream().count());
        assertEquals(2, t.requests.size());
    }

    @Test
    void isLazyAndRestartable() {
        Iterable<Message> it = client.messages().listAutoPaging();
        assertTrue(t.requests.isEmpty());
        t.reply(200, page(true, msg("m1", "2026-12-09T10:00:03Z"), msg("m2", "2026-12-09T10:00:02Z")));
        Iterator<Message> i = it.iterator();
        assertEquals("m1", i.next().getId());
        assertEquals(1, t.requests.size());
        t.reply(200, page(true, msg("m9", "2026-12-09T10:00:03Z")));
        assertEquals("m9", client.messages().listAutoPaging().stream().findFirst().get().getId());
        assertEquals(2, t.requests.size());
    }

    @Test
    void eventsPageOnCreatedAndId() {
        t.reply(200, "{\"data\":[{\"id\":\"ev_1\",\"type\":\"message.sent\",\"created\":\"2026-12-09T10:00:00.500Z\",\"data\":{\"messageId\":\"m\"}}],"
            + "\"hasMore\":true}")
            .reply(200, "{\"data\":[],\"hasMore\":false}");
        List<Event> events = client.events().listAutoPaging(EventListParams.builder().type("message.sent").build()).stream()
            .collect(Collectors.toList());
        assertEquals(1, events.size());
        assertEquals(Instant.parse("2026-12-09T10:00:00.500Z"), events.get(0).getCreated());
        assertEquals("m", events.get(0).getData().get("messageId"));
        assertEquals("https://api.example.test/v1/events?type=message.sent&before=2026-12-09T10%3A00%3A00.500Z&beforeId=ev_1",
            t.requests.get(1).getUri().toString());
    }
}
