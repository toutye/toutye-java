package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code number.quality_changed} event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class NumberQualityChangedEvent extends WebhookEvent {
    /** The event type this class carries. */
    public static final String TYPE = "number.quality_changed";

    @JsonProperty("data")
    private NumberQualityChangedData data;

    private NumberQualityChangedEvent() {
    }

    /**
     * What happened.
     *
     * @return the event data
     */
    public NumberQualityChangedData getData() {
        return data;
    }

    @Override
    public String toString() {
        return "NumberQualityChangedEvent{" + fieldsString() + ", data=" + data + "}";
    }
}
