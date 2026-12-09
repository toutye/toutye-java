package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code template.status_changed} event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class TemplateStatusChangedEvent extends WebhookEvent {
    /** The event type this class carries. */
    public static final String TYPE = "template.status_changed";

    @JsonProperty("data")
    private TemplateStatusChangedData data;

    private TemplateStatusChangedEvent() {
    }

    /**
     * What happened.
     *
     * @return the event data
     */
    public TemplateStatusChangedData getData() {
        return data;
    }

    @Override
    public String toString() {
        return "TemplateStatusChangedEvent{" + fieldsString() + ", data=" + data + "}";
    }
}
