package com.toutye.param;

import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Filters for conversations.list.
 */
public final class ConversationListParams {
    private final Integer limit;
    private final Instant before;
    private final String beforeId;
    private final String status;
    private final String numberId;
    private final String contactId;
    private final String handler;

    private ConversationListParams(Builder b) {
        this.limit = b.limit;
        this.before = b.before;
        this.beforeId = b.beforeId;
        this.status = b.status;
        this.numberId = b.numberId;
        this.contactId = b.contactId;
        this.handler = b.handler;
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
            .numberId(numberId)
            .contactId(contactId)
            .handler(handler);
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
     * open, snoozed or closed.
     *
     * @return the status, or null when unset
     */
    public String getStatus() {
        return status;
    }

    /**
     * Only conversations of this number.
     *
     * @return the numberId, or null when unset
     */
    public String getNumberId() {
        return numberId;
    }

    /**
     * Only conversations with this contact.
     *
     * @return the contactId, or null when unset
     */
    public String getContactId() {
        return contactId;
    }

    /**
     * human, assistant or bot.
     *
     * @return the handler, or null when unset
     */
    public String getHandler() {
        return handler;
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
        if (numberId != null) {
            q.put("numberId", String.valueOf(numberId));
        }
        if (contactId != null) {
            q.put("contactId", String.valueOf(contactId));
        }
        if (handler != null) {
            q.put("handler", String.valueOf(handler));
        }
        return q;
    }

    @Override
    public String toString() {
        return "ConversationListParams{" + "limit=" + limit + ", " + "before=" + before + ", " + "beforeId=" + beforeId + ", " + "status=" + status + ", " + "numberId=" + numberId + ", " + "contactId=" + contactId + ", " + "handler=" + handler + "}";
    }

    /**
     * Builds {@link ConversationListParams}.
     */
    public static final class Builder {
        private Integer limit;
        private Instant before;
        private String beforeId;
        private String status;
        private String numberId;
        private String contactId;
        private String handler;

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
         * open, snoozed or closed.
         *
         * @param status the value, or null to unset
         * @return this builder
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * Only conversations of this number.
         *
         * @param numberId the value, or null to unset
         * @return this builder
         */
        public Builder numberId(String numberId) {
            this.numberId = numberId;
            return this;
        }

        /**
         * Only conversations with this contact.
         *
         * @param contactId the value, or null to unset
         * @return this builder
         */
        public Builder contactId(String contactId) {
            this.contactId = contactId;
            return this;
        }

        /**
         * human, assistant or bot.
         *
         * @param handler the value, or null to unset
         * @return this builder
         */
        public Builder handler(String handler) {
            this.handler = handler;
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public ConversationListParams build() {
            return new ConversationListParams(this);
        }
    }
}
