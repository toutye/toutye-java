package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collections;
import java.util.List;

/**
 * A conversation with its newest messages.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class ConversationWithMessages extends Conversation {
    @JsonProperty("messages")
    private List<Message> messages;
    @JsonProperty("hasMore")
    private boolean hasMore;

    private ConversationWithMessages() {
    }

    /**
     * The newest messages, oldest first.
     *
     * @return the messages
     */
    public List<Message> getMessages() {
        return messages == null ? Collections.emptyList() : Collections.unmodifiableList(messages);
    }

    /**
     * true when there are older messages: read them with messages.list, before and beforeId set from the first one here.
     *
     * @return the hasMore
     */
    public boolean hasMore() {
        return hasMore;
    }

    @Override
    public String toString() {
        return "ConversationWithMessages{" + fieldsString() + ", " + "messages=" + messages + ", " + "hasMore=" + hasMore + "}";
    }
}
