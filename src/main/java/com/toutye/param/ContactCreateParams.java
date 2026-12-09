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
 * What contacts.create creates.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class ContactCreateParams {
    @JsonProperty("name")
    private final String name;
    @JsonProperty("email")
    private final String email;
    @JsonProperty("language")
    private final String language;
    @JsonProperty("fields")
    private final Map<String, String> fields;
    @JsonProperty("tags")
    private final List<String> tags;
    @JsonProperty("phone")
    private final String phone;

    private ContactCreateParams(Builder b) {
        this.name = b.name;
        this.email = b.email;
        this.language = b.language;
        this.fields = b.fields == null ? null : Collections.unmodifiableMap(new LinkedHashMap<>(b.fields));
        this.tags = b.tags == null ? null : Collections.unmodifiableList(new ArrayList<>(b.tags));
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
            .name(name)
            .email(email)
            .language(language)
            .fields(fields)
            .tags(tags)
            .phone(phone);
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
     * Your own fields.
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

    /**
     * The phone in international form.
     *
     * @return the phone, or null when unset
     */
    public String getPhone() {
        return phone;
    }

    @Override
    public String toString() {
        return "ContactCreateParams{" + "name=" + name + ", " + "email=" + email + ", " + "language=" + language + ", " + "fields=" + fields + ", " + "tags=" + tags + ", " + "phone=" + phone + "}";
    }

    /**
     * Builds {@link ContactCreateParams}.
     */
    public static final class Builder {
        private String name;
        private String email;
        private String language;
        private Map<String, String> fields;
        private List<String> tags;
        private String phone;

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
         * Your own fields.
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
         * The phone in international form.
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
        public ContactCreateParams build() {
            return new ContactCreateParams(this);
        }
    }
}
