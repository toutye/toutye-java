package com.toutye.param;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * What conversations.handover sends.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class ConversationHandoverParams {
    @JsonProperty("reason")
    private final String reason;

    private ConversationHandoverParams(Builder b) {
        this.reason = b.reason;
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
            .reason(reason);
    }

    /**
     * Why, shown to your team.
     *
     * @return the reason, or null when unset
     */
    public String getReason() {
        return reason;
    }

    @Override
    public String toString() {
        return "ConversationHandoverParams{" + "reason=" + reason + "}";
    }

    /**
     * Builds {@link ConversationHandoverParams}.
     */
    public static final class Builder {
        private String reason;

        private Builder() {
        }

        /**
         * Why, shown to your team.
         *
         * @param reason the value, or null to unset
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public ConversationHandoverParams build() {
            return new ConversationHandoverParams(this);
        }
    }
}
