package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import java.util.Collections;
import java.util.Map;

/**
 * An event, as sent to your webhook addresses.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class Event {
    @JsonProperty("id")
    private String id;
    @JsonProperty("type")
    private String type;
    @JsonProperty("created")
    private Instant created;
    @JsonProperty("livemode")
    private boolean livemode;
    @JsonProperty("data")
    private Map<String, Object> data;

    private Event() {
    }

    /**
     * The event's id; the same event sent again keeps it, so use it to skip repeats.
     *
     * @return the id
     */
    public String getId() {
        return id;
    }

    /**
     * The event type: see WebhookEvent for each type and its data.
     *
     * @return the type
     */
    public String getType() {
        return type;
    }

    /**
     * When it happened (ISO 8601).
     *
     * @return the created
     */
    public Instant getCreated() {
        return created;
    }

    /**
     * false for an event of the free trial or a test; true for a real one.
     *
     * @return the livemode
     */
    public boolean isLivemode() {
        return livemode;
    }

    /**
     * What happened; its fields depend on the type (see WebhookEvent).
     *
     * @return the data
     */
    public Map<String, Object> getData() {
        return data == null ? Collections.emptyMap() : Collections.unmodifiableMap(data);
    }

    @Override
    public String toString() {
        return "Event{" + "id=" + id + ", " + "type=" + type + ", " + "created=" + created + ", " + "livemode=" + livemode + ", " + "data=" + data + "}";
    }
}
