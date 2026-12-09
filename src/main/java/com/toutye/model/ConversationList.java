package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collections;
import java.util.List;

/**
 * Conversations, newest first.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class ConversationList {
    @JsonProperty("data")
    private List<Conversation> data;

    private ConversationList() {
    }

    /**
     * The data.
     *
     * @return the data
     */
    public List<Conversation> getData() {
        return data == null ? Collections.emptyList() : Collections.unmodifiableList(data);
    }

    @Override
    public String toString() {
        return "ConversationList{" + "data=" + data + "}";
    }
}
