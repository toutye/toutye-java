package com.toutye.param;

import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Filters for events.list.
 */
public final class EventListParams {
    private final Integer limit;
    private final Instant before;
    private final String beforeId;
    private final String type;

    private EventListParams(Builder b) {
        this.limit = b.limit;
        this.before = b.before;
        this.beforeId = b.beforeId;
        this.type = b.type;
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
            .type(type);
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
     * Only events of this type.
     *
     * @return the type, or null when unset
     */
    public String getType() {
        return type;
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
        if (type != null) {
            q.put("type", String.valueOf(type));
        }
        return q;
    }

    @Override
    public String toString() {
        return "EventListParams{" + "limit=" + limit + ", " + "before=" + before + ", " + "beforeId=" + beforeId + ", " + "type=" + type + "}";
    }

    /**
     * Builds {@link EventListParams}.
     */
    public static final class Builder {
        private Integer limit;
        private Instant before;
        private String beforeId;
        private String type;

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
         * Only events of this type.
         *
         * @param type the value, or null to unset
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public EventListParams build() {
            return new EventListParams(this);
        }
    }
}
