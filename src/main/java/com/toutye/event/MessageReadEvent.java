package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code message.read} event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class MessageReadEvent extends WebhookEvent {
    /** The event type this class carries. */
    public static final String TYPE = "message.read";

    @JsonProperty("data")
    private MessageReadData data;

    private MessageReadEvent() {
    }

    /**
     * What happened.
     *
     * @return the event data
     */
    public MessageReadData getData() {
        return data;
    }

    @Override
    public String toString() {
        return "MessageReadEvent{" + fieldsString() + ", data=" + data + "}";
    }
}
