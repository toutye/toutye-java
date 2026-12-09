package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code message.failed} event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class MessageFailedEvent extends WebhookEvent {
    /** The event type this class carries. */
    public static final String TYPE = "message.failed";

    @JsonProperty("data")
    private MessageFailedData data;

    private MessageFailedEvent() {
    }

    /**
     * What happened.
     *
     * @return the event data
     */
    public MessageFailedData getData() {
        return data;
    }

    @Override
    public String toString() {
        return "MessageFailedEvent{" + fieldsString() + ", data=" + data + "}";
    }
}
