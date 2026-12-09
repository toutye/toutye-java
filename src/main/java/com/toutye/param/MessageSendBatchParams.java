package com.toutye.param;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * What messages.sendBatch sends.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class MessageSendBatchParams {
    @JsonProperty("messages")
    private final List<MessageSendParams> messages;

    private MessageSendBatchParams(Builder b) {
        this.messages = b.messages == null ? null : Collections.unmodifiableList(new ArrayList<>(b.messages));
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
            .messages(messages);
    }

    /**
     * The messages, each as for messages.send.
     *
     * @return the messages, or null when unset
     */
    public List<MessageSendParams> getMessages() {
        return messages;
    }

    @Override
    public String toString() {
        return "MessageSendBatchParams{" + "messages=" + messages + "}";
    }

    /**
     * Builds {@link MessageSendBatchParams}.
     */
    public static final class Builder {
        private List<MessageSendParams> messages;

        private Builder() {
        }

        /**
         * The messages, each as for messages.send.
         *
         * @param messages the value, or null to unset
         * @return this builder
         */
        public Builder messages(List<MessageSendParams> messages) {
            this.messages = messages;
            return this;
        }

        /**
         * The messages, each as for messages.send.
         *
         * @param messages the values
         * @return this builder
         */
        public Builder messages(MessageSendParams... messages) {
            this.messages = messages == null ? null : Arrays.asList(messages);
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public MessageSendBatchParams build() {
            return new MessageSendBatchParams(this);
        }
    }
}
