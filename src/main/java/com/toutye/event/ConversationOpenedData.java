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
        return "ConversationOpenedData{" + "conversationId=" + conversationId + ", " + "contactId=" + contactId + ", " + "by=" + by + "}";
    }
}
