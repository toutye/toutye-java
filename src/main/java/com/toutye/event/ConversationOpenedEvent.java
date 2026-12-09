package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code conversation.opened} event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class ConversationOpenedEvent extends WebhookEvent {
    /** The event type this class carries. */
    public static final String TYPE = "conversation.opened";

    @JsonProperty("data")
    private ConversationOpenedData data;

    private ConversationOpenedEvent() {
    }

    /**
     * What happened.
     *
     * @return the event data
     */
    public ConversationOpenedData getData() {
        return data;
    }

    @Override
    public String toString() {
        return "ConversationOpenedEvent{" + fieldsString() + ", data=" + data + "}";
    }
}
