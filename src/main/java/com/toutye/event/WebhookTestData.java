package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The data of a WebhookTest.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class WebhookTestData {
    @JsonProperty("message")
    private String message;

    private WebhookTestData() {
    }

    /**
     * A test sent from the Toutye app; nothing happened.
     *
     * @return the message
     */
    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return "WebhookTestData{" + "message=" + message + "}";
    }
}
