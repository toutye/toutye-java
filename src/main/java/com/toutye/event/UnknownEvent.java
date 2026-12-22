package com.toutye.event;

import java.time.Instant;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * An event of a type this library does not know, with its data
 * as a map. Newer API versions may add types.
 */
public final class UnknownEvent extends WebhookEvent {
    private final Map<String, Object> data;

    /**
     * Creates the event.
     *
     * @param id the id
     * @param type the type
     * @param created when it happened
     * @param data the raw data
     */
    public UnknownEvent(String id, String type, Instant created, Map<String, Object> data) {
        this(id, type, created, false, data);
    }

    /**
     * Creates the event.
     *
     * @param id the id
     * @param type the type
     * @param created when it happened
     * @param livemode false for the free trial or a test
     * @param data the raw data
     */
    public UnknownEvent(String id, String type, Instant created, boolean livemode, Map<String, Object> data) {
        super(id, type, created, livemode);
        this.data = data == null ? Collections.emptyMap() : Collections.unmodifiableMap(new LinkedHashMap<>(data));
    }

    /**
     * The raw data.
     *
     * @return an unmodifiable map
     */
    public Map<String, Object> getData() {
        return data;
    }

    @Override
    public String toString() {
        return "UnknownEvent{" + fieldsString() + ", data=" + data + "}";
    }
}
