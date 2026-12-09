package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code contact.opted_in} event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class ContactOptedInEvent extends WebhookEvent {
    /** The event type this class carries. */
    public static final String TYPE = "contact.opted_in";

    @JsonProperty("data")
    private ContactOptedInData data;

    private ContactOptedInEvent() {
    }

    /**
     * What happened.
     *
     * @return the event data
     */
    public ContactOptedInData getData() {
        return data;
    }

    @Override
    public String toString() {
        return "ContactOptedInEvent{" + fieldsString() + ", data=" + data + "}";
    }
}
