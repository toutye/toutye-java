package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The data of a ConversationOpened.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class ConversationOpenedData {
    @JsonProperty("conversationId")
    private String conversationId;
    @JsonProperty("numberId")
    private String numberId;
    @JsonProperty("contactId")
    private String contactId;
    @JsonProperty("by")
    private String by;

    private ConversationOpenedData() {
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
     * The team member who reopened it; null when the person wrote first.
     *
     * @return the by
     */
    public String getBy() {
        return by;
    }

    @Override
    public String toString() {
        return "ConversationOpenedData{" + "conversationId=" + conversationId + ", " + "numberId=" + numberId + ", " + "contactId=" + contactId + ", " + "by=" + by + "}";
    }
}
