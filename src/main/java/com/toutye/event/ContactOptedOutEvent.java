package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code contact.opted_out} event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class ContactOptedOutEvent extends WebhookEvent {
    /** The event type this class carries. */
    public static final String TYPE = "contact.opted_out";

    @JsonProperty("data")
    private ContactOptedOutData data;

    private ContactOptedOutEvent() {
    }

    /**
     * What happened.
     *
     * @return the event data
     */
    public ContactOptedOutData getData() {
        return data;
    }

    @Override
    public String toString() {
        return "ContactOptedOutEvent{" + fieldsString() + ", data=" + data + "}";
    }
}
