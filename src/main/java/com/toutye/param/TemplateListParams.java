package com.toutye.param;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Filters for templates.list.
 */
public final class TemplateListParams {
    private final String status;
    private final String language;
    private final String name;

    private TemplateListParams(Builder b) {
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
            .status(status)
            .language(language)
            .name(name);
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
        return "TemplateListParams{" + "status=" + status + ", " + "language=" + language + ", " + "name=" + name + "}";
    }

    /**
     * Builds {@link TemplateListParams}.
     */
    public static final class Builder {
        private String status;
        private String language;
        private String name;

        private Builder() {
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
