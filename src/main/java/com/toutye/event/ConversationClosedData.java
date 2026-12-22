package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The data of a ConversationClosed.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class ConversationClosedData {
    @JsonProperty("conversationId")
    private String conversationId;
    @JsonProperty("numberId")
    private String numberId;
    @JsonProperty("contactId")
    private String contactId;
    @JsonProperty("by")
    private String by;

    private ConversationClosedData() {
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
     * The number of yours.
     *
     * @return the numberId
     */
    public String getNumberId() {
        return numberId;
    }

    /**
     * The contactId.
     *
     * @return the contactId
     */
    public String getContactId() {
        return contactId;
    }

    /**
     * The team member who closed it; null for the API or automatic closing.
     *
     * @return the by
     */
    public String getBy() {
        return by;
    }

    @Override
    public String toString() {
        return "ConversationClosedData{" + "conversationId=" + conversationId + ", " + "numberId=" + numberId + ", " + "contactId=" + contactId + ", " + "by=" + by + "}";
    }
}
