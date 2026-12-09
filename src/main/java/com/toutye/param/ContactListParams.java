package com.toutye.param;

import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Filters for contacts.list.
 */
public final class ContactListParams {
    private final Integer limit;
    private final Instant before;
    private final String beforeId;
    private final String search;
    private final String tag;
    private final String phone;

    private ContactListParams(Builder b) {
        this.limit = b.limit;
        this.before = b.before;
        this.beforeId = b.beforeId;
        this.search = b.search;
        this.tag = b.tag;
        this.phone = b.phone;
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
            .search(search)
            .tag(tag)
            .phone(phone);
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
     * Search names and phones.
     *
     * @return the search, or null when unset
     */
    public String getSearch() {
        return search;
    }

    /**
     * Only contacts with this tag.
     *
     * @return the tag, or null when unset
     */
    public String getTag() {
        return tag;
    }

    /**
     * Only the contact with this phone.
     *
     * @return the phone, or null when unset
     */
    public String getPhone() {
        return phone;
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
        if (search != null) {
            q.put("search", String.valueOf(search));
        }
        if (tag != null) {
            q.put("tag", String.valueOf(tag));
        }
        if (phone != null) {
            q.put("phone", String.valueOf(phone));
        }
        return q;
    }

    @Override
    public String toString() {
        return "ContactListParams{" + "limit=" + limit + ", " + "before=" + before + ", " + "beforeId=" + beforeId + ", " + "search=" + search + ", " + "tag=" + tag + ", " + "phone=" + phone + "}";
    }

    /**
     * Builds {@link ContactListParams}.
     */
    public static final class Builder {
        private Integer limit;
        private Instant before;
        private String beforeId;
        private String search;
        private String tag;
        private String phone;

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
         * Search names and phones.
         *
         * @param search the value, or null to unset
         * @return this builder
         */
        public Builder search(String search) {
            this.search = search;
            return this;
        }

        /**
         * Only contacts with this tag.
         *
         * @param tag the value, or null to unset
         * @return this builder
         */
        public Builder tag(String tag) {
            this.tag = tag;
            return this;
        }

        /**
         * Only the contact with this phone.
         *
         * @param phone the value, or null to unset
         * @return this builder
         */
        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public ContactListParams build() {
            return new ContactListParams(this);
        }
    }
}
