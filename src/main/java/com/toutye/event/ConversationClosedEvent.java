package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code conversation.closed} event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class ConversationClosedEvent extends WebhookEvent {
    /** The event type this class carries. */
    public static final String TYPE = "conversation.closed";

    @JsonProperty("data")
    private ConversationClosedData data;

    private ConversationClosedEvent() {
    }

    /**
     * What happened.
     *
     * @return the event data
     */
    public ConversationClosedData getData() {
        return data;
    }

    @Override
    public String toString() {
        return "ConversationClosedEvent{" + fieldsString() + ", data=" + data + "}";
    }
}
