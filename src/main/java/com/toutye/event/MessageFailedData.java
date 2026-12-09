package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;

/**
 * The data of a MessageFailed.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class MessageFailedData {
    @JsonProperty("messageId")
    private String messageId;
    @JsonProperty("conversationId")
    private String conversationId;
    @JsonProperty("to")
    private String to;
    @JsonProperty("campaignId")
    private String campaignId;
    @JsonProperty("at")
    private Instant at;
    @JsonProperty("error")
    private MessageFailedError error;

    private MessageFailedData() {
    }

    /**
     * The messageId.
     *
     * @return the messageId
     */
    public String getMessageId() {
        return messageId;
    }

    /**
     * The conversationId.
     *
     * @return the conversationId
     */
    public String getConversationId() {
        return conversationId;
    }

    /**
     * The recipient's phone.
     *
     * @return the to
     */
    public String getTo() {
        return to;
    }

    /**
     * The campaign it belongs to.
     *
     * @return the campaignId
     */
    public String getCampaignId() {
        return campaignId;
    }

    /**
     * When it happened (ISO 8601).
     *
     * @return the at
     */
    public Instant getAt() {
        return at;
    }

    /**
     * The error.
     *
     * @return the error
     */
    public MessageFailedError getError() {
        return error;
    }

    @Override
    public String toString() {
        return "MessageFailedData{" + "messageId=" + messageId + ", " + "conversationId=" + conversationId + ", " + "to=" + to + ", " + "campaignId=" + campaignId + ", " + "at=" + at + ", " + "error=" + error + "}";
    }
}
