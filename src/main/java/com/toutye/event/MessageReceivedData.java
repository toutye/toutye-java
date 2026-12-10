package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import java.util.Collections;
import java.util.Map;

/**
 * The data of a MessageReceived.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class MessageReceivedData {
    @JsonProperty("messageId")
    private String messageId;
    @JsonProperty("conversationId")
    private String conversationId;
    @JsonProperty("from")
    private String from;
    @JsonProperty("type")
    private String type;
    @JsonProperty("content")
    private Map<String, Object> content;
    @JsonProperty("at")
    private Instant at;

    private MessageReceivedData() {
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
     * The person's phone.
     *
     * @return the from
     */
    public String getFrom() {
        return from;
    }

    /**
     * The type.
     *
     * @return the type
     */
    public String getType() {
        return type;
    }

    /**
     * The message in WhatsApp Cloud API form.
     *
     * @return the content
     */
    public Map<String, Object> getContent() {
        return content == null ? Collections.emptyMap() : Collections.unmodifiableMap(content);
    }

    /**
     * When it arrived (ISO 8601).
     *
     * @return the at
     */
    public Instant getAt() {
        return at;
    }

    @Override
    public String toString() {
        return "MessageReceivedData{" + "messageId=" + messageId + ", " + "conversationId=" + conversationId + ", " + "from=" + from + ", " + "type=" + type + ", " + "content=" + content + ", " + "at=" + at + "}";
    }
}
