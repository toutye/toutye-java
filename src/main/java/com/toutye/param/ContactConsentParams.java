package com.toutye.param;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * What contacts.setConsent records.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class ContactConsentParams {
    @JsonProperty("consent")
    private final String consent;
    @JsonProperty("optedOut")
    private final Boolean optedOut;
    @JsonProperty("proof")
    private final Map<String, Object> proof;

    private ContactConsentParams(Builder b) {
        this.consent = b.consent;
        this.optedOut = b.optedOut;
        this.proof = b.proof == null ? null : Collections.unmodifiableMap(new LinkedHashMap<>(b.proof));
    }

    /**
     * A new builder.
     *
     * @return the builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder holding these values, to make a changed copy.
     *
     * @return the builder
     */
    public Builder toBuilder() {
        return new Builder()
            .consent(consent)
            .optedOut(optedOut)
            .proof(proof);
    }

    /**
     * Marketing consent: granted or withdrawn.
     *
     * @return the consent, or null when unset
     */
    public String getConsent() {
        return consent;
    }

    /**
     * Opted out of all messages.
     *
     * @return the optedOut, or null when unset
     */
    public Boolean getOptedOut() {
        return optedOut;
    }

    /**
     * How the consent was given.
     *
     * @return the proof, or null when unset
     */
    public Map<String, Object> getProof() {
        return proof;
    }

    @Override
    public String toString() {
        return "ContactConsentParams{" + "consent=" + consent + ", " + "optedOut=" + optedOut + ", " + "proof=" + proof + "}";
    }

    /**
     * Builds {@link ContactConsentParams}.
     */
    public static final class Builder {
        private String consent;
        private Boolean optedOut;
        private Map<String, Object> proof;

        private Builder() {
        }

        /**
         * Marketing consent: granted or withdrawn.
         *
         * @param consent the value, or null to unset
         * @return this builder
         */
        public Builder consent(String consent) {
            this.consent = consent;
            return this;
        }

        /**
         * Opted out of all messages.
         *
         * @param optedOut the value, or null to unset
         * @return this builder
         */
        public Builder optedOut(Boolean optedOut) {
            this.optedOut = optedOut;
            return this;
        }

        /**
         * How the consent was given.
         *
         * @param proof the value, or null to unset
         * @return this builder
         */
        public Builder proof(Map<String, Object> proof) {
            this.proof = proof;
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public ContactConsentParams build() {
            return new ContactConsentParams(this);
        }
    }
}
