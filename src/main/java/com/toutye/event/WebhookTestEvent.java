package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code webhook.test} event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class WebhookTestEvent extends WebhookEvent {
    /** The event type this class carries. */
    public static final String TYPE = "webhook.test";

    @JsonProperty("data")
    private WebhookTestData data;

    private WebhookTestEvent() {
    }

    /**
     * What happened.
     *
     * @return the event data
     */
    public WebhookTestData getData() {
        return data;
    }

    @Override
    public String toString() {
        return "WebhookTestEvent{" + fieldsString() + ", data=" + data + "}";
    }
}
