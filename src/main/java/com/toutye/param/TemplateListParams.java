package com.toutye.param;

import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Filters for templates.list.
 */
public final class TemplateListParams {
    private final Integer limit;
    private final Instant before;
    private final String beforeId;
    private final String status;
    private final String language;
    private final String name;

    private TemplateListParams(Builder b) {
        this.limit = b.limit;
        this.before = b.before;
        this.beforeId = b.beforeId;
        this.status = b.status;
        this.language = b.language;
        this.name = b.name;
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
            .language(language)
            .name(name);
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
     * Only templates with this status.
     *
     * @return the status, or null when unset
     */
    public String getStatus() {
        return status;
    }

    /**
     * Only templates in this language.
     *
     * @return the language, or null when unset
     */
    public String getLanguage() {
        return language;
    }

    /**
     * Only templates with this name.
     *
     * @return the name, or null when unset
     */
    public String getName() {
        return name;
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
            q.put("beforeId", beforeId);
        }
        if (status != null) {
            q.put("status", String.valueOf(status));
        }
        if (language != null) {
            q.put("language", String.valueOf(language));
        }
        if (name != null) {
            q.put("name", String.valueOf(name));
        }
        return q;
    }

    @Override
    public String toString() {
        return "TemplateListParams{" + "limit=" + limit + ", " + "before=" + before + ", " + "beforeId=" + beforeId + ", " + "status=" + status + ", " + "language=" + language + ", " + "name=" + name + "}";
    }

    /**
     * Builds {@link TemplateListParams}.
     */
    public static final class Builder {
        private Integer limit;
        private Instant before;
        private String beforeId;
        private String status;
        private String language;
        private String name;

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
         * Only templates with this status.
         *
         * @param status the value, or null to unset
         * @return this builder
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * Only templates in this language.
         *
         * @param language the value, or null to unset
         * @return this builder
         */
        public Builder language(String language) {
            this.language = language;
            return this;
        }

        /**
         * Only templates with this name.
         *
         * @param name the value, or null to unset
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public TemplateListParams build() {
            return new TemplateListParams(this);
        }
    }
}
