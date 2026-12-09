package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code message.sent} event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class MessageSentEvent extends WebhookEvent {
    /** The event type this class carries. */
    public static final String TYPE = "message.sent";

    @JsonProperty("data")
    private MessageSentData data;

    private MessageSentEvent() {
    }

    /**
     * What happened.
     *
     * @return the event data
     */
    public MessageSentData getData() {
        return data;
    }

    @Override
    public String toString() {
        return "MessageSentEvent{" + fieldsString() + ", data=" + data + "}";
    }
}
