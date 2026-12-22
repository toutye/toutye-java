package com.toutye.param;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;

/**
 * States that a person agreed to marketing: kept as proof in their history.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class MarketingConsent {
    @JsonProperty("note")
    private final String note;
    @JsonProperty("at")
    private final Instant at;

    private MarketingConsent(Builder b) {
        this.note = b.note;
        this.at = b.at;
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
            .note(note)
            .at(at);
    }

    /**
     * How they agreed: where, and to what.
     *
     * @return the note, or null when unset
     */
    public String getNote() {
        return note;
    }

    /**
     * When they agreed; without it, now.
     *
     * @return the at, or null when unset
     */
    public Instant getAt() {
        return at;
    }

    @Override
    public String toString() {
        return "MarketingConsent{" + "note=" + note + ", " + "at=" + at + "}";
    }

    /**
     * Builds {@link MarketingConsent}.
     */
    public static final class Builder {
        private String note;
        private Instant at;

        private Builder() {
        }

        /**
         * How they agreed: where, and to what.
         *
         * @param note the value, or null to unset
         * @return this builder
         */
        public Builder note(String note) {
            this.note = note;
            return this;
        }

        /**
         * When they agreed; without it, now.
         *
         * @param at the value, or null to unset
         * @return this builder
         */
        public Builder at(Instant at) {
            this.at = at;
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public MarketingConsent build() {
            return new MarketingConsent(this);
        }
    }
}
