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
        return "ConversationClosedData{" + "conversationId=" + conversationId + ", " + "contactId=" + contactId + ", " + "by=" + by + "}";
    }
}
