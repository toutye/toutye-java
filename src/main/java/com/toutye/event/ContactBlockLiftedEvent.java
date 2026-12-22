package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code contact.block_lifted} event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class ContactBlockLiftedEvent extends WebhookEvent {
    /** The event type this class carries. */
    public static final String TYPE = "contact.block_lifted";

    @JsonProperty("data")
    private ContactBlockLiftedData data;

    private ContactBlockLiftedEvent() {
    }

    /**
     * What happened.
     *
     * @return the event data
     */
    public ContactBlockLiftedData getData() {
        return data;
    }

    @Override
    public String toString() {
        return "ContactBlockLiftedEvent{" + fieldsString() + ", data=" + data + "}";
    }
}
