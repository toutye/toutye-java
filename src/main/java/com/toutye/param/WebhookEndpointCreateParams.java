package com.toutye.param;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * What webhookEndpoints.create creates.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class WebhookEndpointCreateParams {
    @JsonProperty("url")
    private final String url;
    @JsonProperty("events")
    private final List<String> events;

    private WebhookEndpointCreateParams(Builder b) {
        this.url = b.url;
        this.events = b.events == null ? null : Collections.unmodifiableList(new ArrayList<>(b.events));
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
            .url(url)
            .events(events);
    }

    /**
     * Your https address that receives the events.
     *
     * @return the url, or null when unset
     */
    public String getUrl() {
        return url;
    }

    /**
     * The event types to receive; * for all.
     *
     * @return the events, or null when unset
     */
    public List<String> getEvents() {
        return events;
    }

    @Override
    public String toString() {
        return "WebhookEndpointCreateParams{" + "url=" + url + ", " + "events=" + events + "}";
    }

    /**
     * Builds {@link WebhookEndpointCreateParams}.
     */
    public static final class Builder {
        private String url;
        private List<String> events;

        private Builder() {
        }

        /**
         * Your https address that receives the events.
         *
         * @param url the value, or null to unset
         * @return this builder
         */
        public Builder url(String url) {
            this.url = url;
            return this;
        }

        /**
         * The event types to receive; * for all.
         *
         * @param events the value, or null to unset
         * @return this builder
         */
        public Builder events(List<String> events) {
            this.events = events;
            return this;
        }

        /**
         * The event types to receive; * for all.
         *
         * @param events the values
         * @return this builder
         */
        public Builder events(String... events) {
            this.events = events == null ? null : Arrays.asList(events);
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public WebhookEndpointCreateParams build() {
            return new WebhookEndpointCreateParams(this);
        }
    }
}
