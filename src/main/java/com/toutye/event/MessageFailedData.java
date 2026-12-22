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
    @JsonProperty("numberId")
    private String numberId;
    @JsonProperty("clientRef")
    private String clientRef;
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
     * The number of yours that sent it.
     *
     * @return the numberId
     */
    public String getNumberId() {
        return numberId;
    }

    /**
     * Your own reference, as you gave it with the message.
     *
     * @return the clientRef
     */
    public String getClientRef() {
        return clientRef;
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
        return "MessageFailedData{" + "messageId=" + messageId + ", " + "conversationId=" + conversationId + ", " + "to=" + to + ", " + "campaignId=" + campaignId + ", " + "numberId=" + numberId + ", " + "clientRef=" + clientRef + ", " + "at=" + at + ", " + "error=" + error + "}";
    }
}
