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
    @JsonProperty("numberId")
    private String numberId;
    @JsonProperty("from")
    private String from;
    @JsonProperty("name")
    private String name;
    @JsonProperty("userId")
    private String userId;
    @JsonProperty("username")
    private String username;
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
     * The number of yours the person wrote to.
     *
     * @return the numberId
     */
    public String getNumberId() {
        return numberId;
    }

    /**
     * The person's phone; null when WhatsApp shares none.
     *
     * @return the from
     */
    public String getFrom() {
        return from;
    }

    /**
     * The person's name, when known.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * WhatsApp's id of this person for your business.
     *
     * @return the userId
     */
    public String getUserId() {
        return userId;
    }

    /**
     * Their WhatsApp username, when they have one.
     *
     * @return the username
     */
    public String getUsername() {
        return username;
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
        return "MessageReceivedData{" + "messageId=" + messageId + ", " + "conversationId=" + conversationId + ", " + "numberId=" + numberId + ", " + "from=" + from + ", " + "name=" + name + ", " + "userId=" + userId + ", " + "username=" + username + ", " + "type=" + type + ", " + "content=" + content + ", " + "at=" + at + "}";
    }
}
