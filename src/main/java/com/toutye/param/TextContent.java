package com.toutye.param;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A text message's content.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class TextContent {
    @JsonProperty("body")
    private final String body;
    @JsonProperty("previewUrl")
    private final Boolean previewUrl;

    private TextContent(Builder b) {
        this.body = b.body;
        this.previewUrl = b.previewUrl;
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
            .body(body)
            .previewUrl(previewUrl);
    }

    /**
     * A text with no link preview setting.
     *
     * @param body the text
     * @return the content
     */
    public static TextContent of(String body) {
        return builder().body(body).build();
    }

    /**
     * The text (up to 4096 characters).
     *
     * @return the body, or null when unset
     */
    public String getBody() {
        return body;
    }

    /**
     * Show a preview of the first link.
     *
     * @return the previewUrl, or null when unset
     */
    public Boolean getPreviewUrl() {
        return previewUrl;
    }

    @Override
    public String toString() {
        return "TextContent{" + "body=" + body + ", " + "previewUrl=" + previewUrl + "}";
    }

    /**
     * Builds {@link TextContent}.
     */
    public static final class Builder {
        private String body;
        private Boolean previewUrl;

        private Builder() {
        }

        /**
         * The text (up to 4096 characters).
         *
         * @param body the value, or null to unset
         * @return this builder
         */
        public Builder body(String body) {
            this.body = body;
            return this;
        }

        /**
         * Show a preview of the first link.
         *
         * @param previewUrl the value, or null to unset
         * @return this builder
         */
        public Builder previewUrl(Boolean previewUrl) {
            this.previewUrl = previewUrl;
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public TextContent build() {
            return new TextContent(this);
        }
    }
}
