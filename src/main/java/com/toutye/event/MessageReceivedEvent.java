package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code message.received} event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class MessageReceivedEvent extends WebhookEvent {
    /** The event type this class carries. */
    public static final String TYPE = "message.received";

    @JsonProperty("data")
    private MessageReceivedData data;

    private MessageReceivedEvent() {
    }

    /**
     * What happened.
     *
     * @return the event data
     */
    public MessageReceivedData getData() {
        return data;
    }

    @Override
    public String toString() {
        return "MessageReceivedEvent{" + fieldsString() + ", data=" + data + "}";
    }
}
