package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code message.delivered} event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class MessageDeliveredEvent extends WebhookEvent {
    /** The event type this class carries. */
    public static final String TYPE = "message.delivered";

    @JsonProperty("data")
    private MessageDeliveredData data;

    private MessageDeliveredEvent() {
    }

    /**
     * What happened.
     *
     * @return the event data
     */
    public MessageDeliveredData getData() {
        return data;
    }

    @Override
    public String toString() {
        return "MessageDeliveredEvent{" + fieldsString() + ", data=" + data + "}";
    }
}
