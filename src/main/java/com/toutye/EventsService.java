package com.toutye;

import com.toutye.model.Event;
import com.toutye.model.EventList;
import com.toutye.param.EventListParams;
import java.util.Map;

/**
 * Events: {@code /v1/events}.
 */
public final class EventsService {
    private final Requester r;

    EventsService(Requester r) {
        this.r = r;
    }

    /**
     * One page of events, newest first.
     *
     * @return the answer
     */
    public EventList list() {
        return list(null);
    }

    /**
     * One page of events, newest first.
     *
     * @param params the params, or null
     * @return the answer
     */
    public EventList list(EventListParams params) {
        return r.json("GET", "/v1/events", params == null ? null : params.toQueryParams(), null, EventList.class, null);
    }

    /**
     * Every event, page after page, fetched as you iterate.
     *
     * @return the items
     */
    public AutoPagingIterable<Event> listAutoPaging() {
        return listAutoPaging(null);
    }

    /**
     * Every event matching the filters, page after page, fetched as you iterate.
     *
     * @param params filters, or null
     * @return the items
     */
    public AutoPagingIterable<Event> listAutoPaging(EventListParams params) {
        EventListParams p = params == null ? EventListParams.builder().build() : params;
        return new AutoPagingIterable<>((before, beforeId) -> {
            Map<String, String> q = p.toQueryParams();
            Paging.setCursor(q, before, beforeId);
            EventList page = r.json("GET", "/v1/events", q, null, EventList.class, null);
            return new AutoPagingIterable.Page<>(page.getData(), page.hasMore());
        }, p.getBefore(), p.getBeforeId(), Event::getCreated, Event::getId);
    }
}
