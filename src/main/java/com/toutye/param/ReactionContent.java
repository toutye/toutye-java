package com.toutye.param;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A reaction to a message.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class ReactionContent {
    @JsonProperty("messageId")
    private final String messageId;
    @JsonProperty("emoji")
    private final String emoji;

    private ReactionContent(Builder b) {
        this.messageId = b.messageId;
        this.emoji = b.emoji;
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
            .messageId(messageId)
            .emoji(emoji);
    }

    /**
     * A reaction.
     *
     * @param messageId the message reacted to
     * @param emoji the emoji
     * @return the content
     */
    public static ReactionContent of(String messageId, String emoji) {
        return builder().messageId(messageId).emoji(emoji).build();
    }

    /**
     * The id of the message reacted to.
     *
     * @return the messageId, or null when unset
     */
    public String getMessageId() {
        return messageId;
    }

    /**
     * The emoji; empty removes the reaction.
     *
     * @return the emoji, or null when unset
     */
    public String getEmoji() {
        return emoji;
    }

    @Override
    public String toString() {
        return "ReactionContent{" + "messageId=" + messageId + ", " + "emoji=" + emoji + "}";
    }

    /**
     * Builds {@link ReactionContent}.
     */
    public static final class Builder {
        private String messageId;
        private String emoji;

        private Builder() {
        }

        /**
         * The id of the message reacted to.
         *
         * @param messageId the value, or null to unset
         * @return this builder
         */
        public Builder messageId(String messageId) {
            this.messageId = messageId;
            return this;
        }

        /**
         * The emoji; empty removes the reaction.
         *
         * @param emoji the value, or null to unset
         * @return this builder
         */
        public Builder emoji(String emoji) {
            this.emoji = emoji;
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public ReactionContent build() {
            return new ReactionContent(this);
        }
    }
}
