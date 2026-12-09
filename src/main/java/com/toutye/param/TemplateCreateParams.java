package com.toutye.param;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * What templates.create submits.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class TemplateCreateParams {
    @JsonProperty("numberId")
    private final String numberId;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("language")
    private final String language;
    @JsonProperty("category")
    private final String category;
    @JsonProperty("components")
    private final List<Map<String, Object>> components;

    private TemplateCreateParams(Builder b) {
        this.numberId = b.numberId;
        this.name = b.name;
        this.language = b.language;
        this.category = b.category;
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
            .numberId(numberId)
            .name(name)
            .language(language)
            .category(category)
            .components(components);
    }

    /**
     * The number whose WhatsApp account will own the template.
     *
     * @return the numberId, or null when unset
     */
    public String getNumberId() {
        return numberId;
    }

    /**
     * The template's name: lower case, digits and underscores.
     *
     * @return the name, or null when unset
     */
    public String getName() {
        return name;
    }

    /**
     * The language code, such as en or fr.
     *
     * @return the language, or null when unset
     */
    public String getLanguage() {
        return language;
    }

    /**
     * marketing, utility or authentication.
     *
     * @return the category, or null when unset
     */
    public String getCategory() {
        return category;
    }

    /**
     * Components in WhatsApp Cloud API form.
     *
     * @return the components, or null when unset
     */
    public List<Map<String, Object>> getComponents() {
        return components;
    }

    @Override
    public String toString() {
        return "TemplateCreateParams{" + "numberId=" + numberId + ", " + "name=" + name + ", " + "language=" + language + ", " + "category=" + category + ", " + "components=" + components + "}";
    }

    /**
     * Builds {@link TemplateCreateParams}.
     */
    public static final class Builder {
        private String numberId;
        private String name;
        private String language;
        private String category;
        private List<Map<String, Object>> components;

        private Builder() {
        }

        /**
         * The number whose WhatsApp account will own the template.
         *
         * @param numberId the value, or null to unset
         * @return this builder
         */
        public Builder numberId(String numberId) {
            this.numberId = numberId;
            return this;
        }

        /**
         * The template's name: lower case, digits and underscores.
         *
         * @param name the value, or null to unset
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The language code, such as en or fr.
         *
         * @param language the value, or null to unset
         * @return this builder
         */
        public Builder language(String language) {
            this.language = language;
            return this;
        }

        /**
         * marketing, utility or authentication.
         *
         * @param category the value, or null to unset
         * @return this builder
         */
        public Builder category(String category) {
            this.category = category;
            return this;
        }

        /**
         * Components in WhatsApp Cloud API form.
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
        public TemplateCreateParams build() {
            return new TemplateCreateParams(this);
        }
    }
}
