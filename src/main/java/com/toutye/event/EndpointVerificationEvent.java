package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code endpoint.verification} event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class EndpointVerificationEvent extends WebhookEvent {
    /** The event type this class carries. */
    public static final String TYPE = "endpoint.verification";

    @JsonProperty("data")
    private EndpointVerificationData data;

    private EndpointVerificationEvent() {
    }

    /**
     * What happened.
     *
     * @return the event data
     */
    public EndpointVerificationData getData() {
        return data;
    }

    @Override
    public String toString() {
        return "EndpointVerificationEvent{" + fieldsString() + ", data=" + data + "}";
    }
}
