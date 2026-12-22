package com.toutye.param;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * What contacts.update changes; unset fields stay as they are.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class ContactUpdateParams {
    @JsonProperty("name")
    private final String name;
    @JsonProperty("email")
    private final String email;
    @JsonProperty("language")
    private final String language;
    @JsonProperty("fields")
    @JsonInclude(value = JsonInclude.Include.NON_NULL, content = JsonInclude.Include.ALWAYS)
    private final Map<String, String> fields;
    @JsonProperty("tags")
    private final List<String> tags;

    private ContactUpdateParams(Builder b) {
        this.name = b.name;
        this.email = b.email;
        this.language = b.language;
        this.fields = b.fields == null ? null : Collections.unmodifiableMap(new LinkedHashMap<>(b.fields));
        this.tags = b.tags == null ? null : Collections.unmodifiableList(new ArrayList<>(b.tags));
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
            .name(name)
            .email(email)
            .language(language)
            .fields(fields)
            .tags(tags);
    }

    /**
     * The person's name.
     *
     * @return the name, or null when unset
     */
    public String getName() {
        return name;
    }

    /**
     * The person's email.
     *
     * @return the email, or null when unset
     */
    public String getEmail() {
        return email;
    }

    /**
     * The person's language code, such as fr.
     *
     * @return the language, or null when unset
     */
    public String getLanguage() {
        return language;
    }

    /**
     * Your own fields to change, by name; a null value removes one, and the others stay as they are.
     *
     * @return the fields, or null when unset
     */
    public Map<String, String> getFields() {
        return fields;
    }

    /**
     * Tags.
     *
     * @return the tags, or null when unset
     */
    public List<String> getTags() {
        return tags;
    }

    @Override
    public String toString() {
        return "ContactUpdateParams{" + "name=" + name + ", " + "email=" + email + ", " + "language=" + language + ", " + "fields=" + fields + ", " + "tags=" + tags + "}";
    }

    /**
     * Builds {@link ContactUpdateParams}.
     */
    public static final class Builder {
        private String name;
        private String email;
        private String language;
        private Map<String, String> fields;
        private List<String> tags;

        private Builder() {
        }

        /**
         * The person's name.
         *
         * @param name the value, or null to unset
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The person's email.
         *
         * @param email the value, or null to unset
         * @return this builder
         */
        public Builder email(String email) {
            this.email = email;
            return this;
        }

        /**
         * The person's language code, such as fr.
         *
         * @param language the value, or null to unset
         * @return this builder
         */
        public Builder language(String language) {
            this.language = language;
            return this;
        }

        /**
         * Your own fields to change, by name; a null value removes one, and the others stay as they are.
         *
         * @param fields the value, or null to unset
         * @return this builder
         */
        public Builder fields(Map<String, String> fields) {
            this.fields = fields;
            return this;
        }

        /**
         * Tags.
         *
         * @param tags the value, or null to unset
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = tags;
            return this;
        }

        /**
         * Tags.
         *
         * @param tags the values
         * @return this builder
         */
        public Builder tags(String... tags) {
            this.tags = tags == null ? null : Arrays.asList(tags);
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public ContactUpdateParams build() {
            return new ContactUpdateParams(this);
        }
    }
}
