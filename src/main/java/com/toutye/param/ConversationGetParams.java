package com.toutye.param;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Options for conversations.get.
 */
public final class ConversationGetParams {
    private final Integer limit;

    private ConversationGetParams(Builder b) {
        this.limit = b.limit;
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
            .limit(limit);
    }

    /**
     * How many of the latest messages to include.
     *
     * @return the limit, or null when unset
     */
    public Integer getLimit() {
        return limit;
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
        return q;
    }

    @Override
    public String toString() {
        return "ConversationGetParams{" + "limit=" + limit + "}";
    }

    /**
     * Builds {@link ConversationGetParams}.
     */
    public static final class Builder {
        private Integer limit;

        private Builder() {
        }

        /**
         * How many of the latest messages to include.
         *
         * @param limit the value, or null to unset
         * @return this builder
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public ConversationGetParams build() {
            return new ConversationGetParams(this);
        }
    }
}
