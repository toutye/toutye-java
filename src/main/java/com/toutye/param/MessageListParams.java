package com.toutye.param;

import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Filters for messages.list.
 */
public final class MessageListParams {
    private final Integer limit;
    private final Instant before;
    private final String beforeId;
    private final String status;
    private final String direction;
    private final String from;
    private final String conversationId;
    private final String contactId;
    private final String clientRef;
    private final Instant since;

    private MessageListParams(Builder b) {
        this.limit = b.limit;
        this.before = b.before;
        this.beforeId = b.beforeId;
        this.status = b.status;
        this.direction = b.direction;
        this.from = b.from;
        this.conversationId = b.conversationId;
        this.contactId = b.contactId;
        this.clientRef = b.clientRef;
        this.since = b.since;
    }

    /**
     * A new builder.
     *
     * @return the builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder holding these values, to make a changed copy.
     *
     * @return the builder
     */
    public Builder toBuilder() {
        return new Builder()
            .limit(limit)
            .before(before)
            .beforeId(beforeId)
            .status(status)
            .direction(direction)
            .from(from)
            .conversationId(conversationId)
            .contactId(contactId)
            .clientRef(clientRef)
            .since(since);
    }

    /**
     * How many items a page holds (the server caps it).
     *
     * @return the limit, or null when unset
     */
    public Integer getLimit() {
        return limit;
    }

    /**
     * Only items created before this time.
     *
     * @return the before, or null when unset
     */
    public Instant getBefore() {
        return before;
    }

    /**
     * With before: the id of the last item you have, so items sharing its time are not skipped.
     *
     * @return the beforeId, or null when unset
     */
    public String getBeforeId() {
        return beforeId;
    }

    /**
     * Only messages with this status.
     *
     * @return the status, or null when unset
     */
    public String getStatus() {
        return status;
    }

    /**
     * in or out.
     *
     * @return the direction, or null when unset
     */
    public String getDirection() {
        return direction;
    }

    /**
     * Only messages of this number id.
     *
     * @return the from, or null when unset
     */
    public String getFrom() {
        return from;
    }

    /**
     * Only messages of this conversation.
     *
     * @return the conversationId, or null when unset
     */
    public String getConversationId() {
        return conversationId;
    }

    /**
     * Only messages with this contact.
     *
     * @return the contactId, or null when unset
     */
    public String getContactId() {
        return contactId;
    }

    /**
     * Only messages with this clientRef.
     *
     * @return the clientRef, or null when unset
     */
    public String getClientRef() {
        return clientRef;
    }

    /**
     * Only messages created at or after this time.
     *
     * @return the since, or null when unset
     */
    public Instant getSince() {
        return since;
    }

    /**
     * The query parameters these filters send; unset ones are left out.
     *
     * @return an ordered map of names to values
     */
    public Map<String, String> toQueryParams() {
        Map<String, String> q = new LinkedHashMap<>();
        if (limit != null) {
            q.put("limit", String.valueOf(limit));
        }
        if (before != null) {
            q.put("before", DateTimeFormatter.ISO_INSTANT.format(before));
        }
        if (beforeId != null) {
            q.put("beforeId", String.valueOf(beforeId));
        }
        if (status != null) {
            q.put("status", String.valueOf(status));
        }
        if (direction != null) {
            q.put("direction", String.valueOf(direction));
        }
        if (from != null) {
            q.put("from", String.valueOf(from));
        }
        if (conversationId != null) {
            q.put("conversationId", String.valueOf(conversationId));
        }
        if (contactId != null) {
            q.put("contactId", String.valueOf(contactId));
        }
        if (clientRef != null) {
            q.put("clientRef", String.valueOf(clientRef));
        }
        if (since != null) {
            q.put("since", DateTimeFormatter.ISO_INSTANT.format(since));
        }
        return q;
    }

    @Override
    public String toString() {
        return "MessageListParams{" + "limit=" + limit + ", " + "before=" + before + ", " + "beforeId=" + beforeId + ", " + "status=" + status + ", " + "direction=" + direction + ", " + "from=" + from + ", " + "conversationId=" + conversationId + ", " + "contactId=" + contactId + ", " + "clientRef=" + clientRef + ", " + "since=" + since + "}";
    }

    /**
     * Builds {@link MessageListParams}.
     */
    public static final class Builder {
        private Integer limit;
        private Instant before;
        private String beforeId;
        private String status;
        private String direction;
        private String from;
        private String conversationId;
        private String contactId;
        private String clientRef;
        private Instant since;

        private Builder() {
        }

        /**
         * How many items a page holds (the server caps it).
         *
         * @param limit the value, or null to unset
         * @return this builder
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /**
         * Only items created before this time.
         *
         * @param before the value, or null to unset
         * @return this builder
         */
        public Builder before(Instant before) {
            this.before = before;
            return this;
        }

        /**
         * With before: the id of the last item you have, so items sharing its time are not skipped.
         *
         * @param beforeId the value, or null to unset
         * @return this builder
         */
        public Builder beforeId(String beforeId) {
            this.beforeId = beforeId;
            return this;
        }

        /**
         * Only messages with this status.
         *
         * @param status the value, or null to unset
         * @return this builder
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * in or out.
         *
         * @param direction the value, or null to unset
         * @return this builder
         */
        public Builder direction(String direction) {
            this.direction = direction;
            return this;
        }

        /**
         * Only messages of this number id.
         *
         * @param from the value, or null to unset
         * @return this builder
         */
        public Builder from(String from) {
            this.from = from;
            return this;
        }

        /**
         * Only messages of this conversation.
         *
         * @param conversationId the value, or null to unset
         * @return this builder
         */
        public Builder conversationId(String conversationId) {
            this.conversationId = conversationId;
            return this;
        }

        /**
         * Only messages with this contact.
         *
         * @param contactId the value, or null to unset
         * @return this builder
         */
        public Builder contactId(String contactId) {
            this.contactId = contactId;
            return this;
        }

        /**
         * Only messages with this clientRef.
         *
         * @param clientRef the value, or null to unset
         * @return this builder
         */
        public Builder clientRef(String clientRef) {
            this.clientRef = clientRef;
            return this;
        }

        /**
         * Only messages created at or after this time.
         *
         * @param since the value, or null to unset
         * @return this builder
         */
        public Builder since(Instant since) {
            this.since = since;
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public MessageListParams build() {
            return new MessageListParams(this);
        }
    }
}
