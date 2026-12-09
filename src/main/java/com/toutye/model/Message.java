package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import java.util.Collections;
import java.util.Map;

/**
 * A WhatsApp message, sent or received.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class Message {
    @JsonProperty("id")
    private String id;
    @JsonProperty("conversationId")
    private String conversationId;
    @JsonProperty("contactId")
    private String contactId;
    @JsonProperty("from")
    private String from;
    @JsonProperty("to")
    private String to;
    @JsonProperty("direction")
    private String direction;
    @JsonProperty("type")
    private String type;
    @JsonProperty("content")
    private Map<String, Object> content;
    @JsonProperty("status")
    private String status;
    @JsonProperty("error")
    private MessageError error;
    @JsonProperty("category")
    private String category;
    @JsonProperty("priceMicros")
    private Long priceMicros;
    @JsonProperty("source")
    private String source;
    @JsonProperty("clientRef")
    private String clientRef;
    @JsonProperty("scheduledAt")
    private Instant scheduledAt;
    @JsonProperty("sentAt")
    private Instant sentAt;
    @JsonProperty("deliveredAt")
    private Instant deliveredAt;
    @JsonProperty("readAt")
    private Instant readAt;
    @JsonProperty("failedAt")
    private Instant failedAt;
    @JsonProperty("erasedAt")
    private Instant erasedAt;
    @JsonProperty("createdAt")
    private Instant createdAt;

    private Message() {
    }

    /**
     * The id.
     *
     * @return the id
     */
    public String getId() {
        return id;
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
     * The id of your number that sent or received it.
     *
     * @return the from
     */
    public String getFrom() {
        return from;
    }

    /**
     * The recipient's phone, for messages you send; null for messages received.
     *
     * @return the to
     */
    public String getTo() {
        return to;
    }

    /**
     * out (sent by you) or in (received).
     *
     * @return the direction
     */
    public String getDirection() {
        return direction;
    }

    /**
     * text, image, video, audio, document, sticker, location, contacts, interactive, reaction, template, ...
     *
     * @return the type
     */
    public String getType() {
        return type;
    }

    /**
     * The message in WhatsApp Cloud API form; null once erased.
     *
     * @return the content
     */
    public Map<String, Object> getContent() {
        return content == null ? Collections.emptyMap() : Collections.unmodifiableMap(content);
    }

    /**
     * scheduled, queued, sending, sent, delivered, read, failed, cancelled (out), or received (in).
     *
     * @return the status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Why it failed, when it failed.
     *
     * @return the error
     */
    public MessageError getError() {
        return error;
    }

    /**
     * Meta's pricing category: marketing, utility, authentication or service.
     *
     * @return the category
     */
    public String getCategory() {
        return category;
    }

    /**
     * What it cost, in micros of your wallet currency.
     *
     * @return the priceMicros
     */
    public Long getPriceMicros() {
        return priceMicros;
    }

    /**
     * Where it came from: console, api, campaign, auto_reply, assistant, bot, sandbox or system.
     *
     * @return the source
     */
    public String getSource() {
        return source;
    }

    /**
     * Your own reference, as you sent it.
     *
     * @return the clientRef
     */
    public String getClientRef() {
        return clientRef;
    }

    /**
     * When it is to be sent, for a scheduled message.
     *
     * @return the scheduledAt
     */
    public Instant getScheduledAt() {
        return scheduledAt;
    }

    /**
     * When WhatsApp accepted it.
     *
     * @return the sentAt
     */
    public Instant getSentAt() {
        return sentAt;
    }

    /**
     * When it reached the phone.
     *
     * @return the deliveredAt
     */
    public Instant getDeliveredAt() {
        return deliveredAt;
    }

    /**
     * When the person read it.
     *
     * @return the readAt
     */
    public Instant getReadAt() {
        return readAt;
    }

    /**
     * When it failed.
     *
     * @return the failedAt
     */
    public Instant getFailedAt() {
        return failedAt;
    }

    /**
     * When its content was erased.
     *
     * @return the erasedAt
     */
    public Instant getErasedAt() {
        return erasedAt;
    }

    /**
     * When Toutye received or admitted it.
     *
     * @return the createdAt
     */
    public Instant getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "Message{" + "id=" + id + ", " + "conversationId=" + conversationId + ", " + "contactId=" + contactId + ", " + "from=" + from + ", " + "to=" + to + ", " + "direction=" + direction + ", " + "type=" + type + ", " + "content=" + content + ", " + "status=" + status + ", " + "error=" + error + ", " + "category=" + category + ", " + "priceMicros=" + priceMicros + ", " + "source=" + source + ", " + "clientRef=" + clientRef + ", " + "scheduledAt=" + scheduledAt + ", " + "sentAt=" + sentAt + ", " + "deliveredAt=" + deliveredAt + ", " + "readAt=" + readAt + ", " + "failedAt=" + failedAt + ", " + "erasedAt=" + erasedAt + ", " + "createdAt=" + createdAt + "}";
    }
}
