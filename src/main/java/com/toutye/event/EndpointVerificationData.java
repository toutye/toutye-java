package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The data of a EndpointVerification.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class EndpointVerificationData {
    @JsonProperty("challenge")
    private String challenge;

    private EndpointVerificationData() {
    }

    /**
     * Answer 200 with this value as the body, or as { "challenge": ... }.
     *
     * @return the challenge
     */
    public String getChallenge() {
        return challenge;
    }

    @Override
    public String toString() {
        return "EndpointVerificationData{" + "challenge=" + challenge + "}";
    }
}
