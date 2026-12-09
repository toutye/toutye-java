package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A new webhook address, with its signing secret.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class WebhookEndpointCreated extends WebhookEndpoint {
    @JsonProperty("secret")
    private String secret;
    @JsonProperty("verified")
    private boolean verified;
    @JsonProperty("problem")
    private String problem;

    private WebhookEndpointCreated() {
    }

    /**
     * The signing secret, shown only now. Keep it to check the Toutye-Signature header.
     *
     * @return the secret
     */
    public String getSecret() {
        return secret;
    }

    /**
     * true when the address answered the challenge.
     *
     * @return the verified
     */
    public boolean isVerified() {
        return verified;
    }

    /**
     * Why it is not verified yet, and what to do.
     *
     * @return the problem
     */
    public String getProblem() {
        return problem;
    }

    @Override
    public String toString() {
        return "WebhookEndpointCreated{" + fieldsString() + ", " + "secret=" + secret + ", " + "verified=" + verified + ", " + "problem=" + problem + "}";
    }
}
