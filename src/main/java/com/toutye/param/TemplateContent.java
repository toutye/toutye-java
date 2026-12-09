package com.toutye.param;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * A template message: the template by id, or by name and language, with its parameters.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class TemplateContent {
    @JsonProperty("id")
    private final String id;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("language")
    private final String language;
    @JsonProperty("parameters")
    private final List<String> parameters;
    @JsonProperty("components")
    private final List<Map<String, Object>> components;

    private TemplateContent(Builder b) {
        this.id = b.id;
        this.name = b.name;
        this.language = b.language;
        this.parameters = b.parameters == null ? null : Collections.unmodifiableList(new ArrayList<>(b.parameters));
        this.components = b.components == null ? null : Collections.unmodifiableList(new ArrayList<>(b.components));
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
            .id(id)
            .name(name)
            .language(language)
            .parameters(parameters)
            .components(components);
    }

    /**
     * The template's id.
     *
     * @return the id, or null when unset
     */
    public String getId() {
        return id;
    }

    /**
     * The template's name (with language).
     *
     * @return the name, or null when unset
     */
    public String getName() {
        return name;
    }

    /**
     * The template's language code, such as en or fr.
     *
     * @return the language, or null when unset
     */
    public String getLanguage() {
        return language;
    }

    /**
     * The body's {{1}}, {{2}}... values, in order.
     *
     * @return the parameters, or null when unset
     */
    public List<String> getParameters() {
        return parameters;
    }

    /**
     * Components in WhatsApp Cloud API form, for headers and buttons.
     *
     * @return the components, or null when unset
     */
    public List<Map<String, Object>> getComponents() {
        return components;
    }

    @Override
    public String toString() {
        return "TemplateContent{" + "id=" + id + ", " + "name=" + name + ", " + "language=" + language + ", " + "parameters=" + parameters + ", " + "components=" + components + "}";
    }

    /**
     * Builds {@link TemplateContent}.
     */
    public static final class Builder {
        private String id;
        private String name;
        private String language;
        private List<String> parameters;
        private List<Map<String, Object>> components;

        private Builder() {
        }

        /**
         * The template's id.
         *
         * @param id the value, or null to unset
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The template's name (with language).
         *
         * @param name the value, or null to unset
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The template's language code, such as en or fr.
         *
         * @param language the value, or null to unset
         * @return this builder
         */
        public Builder language(String language) {
            this.language = language;
            return this;
        }

        /**
         * The body's {{1}}, {{2}}... values, in order.
         *
         * @param parameters the value, or null to unset
         * @return this builder
         */
        public Builder parameters(List<String> parameters) {
            this.parameters = parameters;
            return this;
        }

        /**
         * The body's {{1}}, {{2}}... values, in order.
         *
         * @param parameters the values
         * @return this builder
         */
        public Builder parameters(String... parameters) {
            this.parameters = parameters == null ? null : Arrays.asList(parameters);
            return this;
        }

        /**
         * Components in WhatsApp Cloud API form, for headers and buttons.
         *
         * @param components the value, or null to unset
         * @return this builder
         */
        public Builder components(List<Map<String, Object>> components) {
            this.components = components;
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public TemplateContent build() {
            return new TemplateContent(this);
        }
    }
}
