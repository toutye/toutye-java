package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code contact.erased} event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class ContactErasedEvent extends WebhookEvent {
    /** The event type this class carries. */
    public static final String TYPE = "contact.erased";

    @JsonProperty("data")
    private ContactErasedData data;

    private ContactErasedEvent() {
    }

    /**
     * What happened.
     *
     * @return the event data
     */
    public ContactErasedData getData() {
        return data;
    }

    @Override
    public String toString() {
        return "ContactErasedEvent{" + fieldsString() + ", data=" + data + "}";
    }
}
