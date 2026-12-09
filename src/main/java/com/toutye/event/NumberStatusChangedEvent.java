package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code number.status_changed} event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class NumberStatusChangedEvent extends WebhookEvent {
    /** The event type this class carries. */
    public static final String TYPE = "number.status_changed";

    @JsonProperty("data")
    private NumberStatusChangedData data;

    private NumberStatusChangedEvent() {
    }

    /**
     * What happened.
     *
     * @return the event data
     */
    public NumberStatusChangedData getData() {
        return data;
    }

    @Override
    public String toString() {
        return "NumberStatusChangedEvent{" + fieldsString() + ", data=" + data + "}";
    }
}
