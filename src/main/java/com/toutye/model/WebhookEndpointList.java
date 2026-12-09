package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collections;
import java.util.List;

/**
 * Your webhook addresses.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class WebhookEndpointList {
    @JsonProperty("data")
    private List<WebhookEndpoint> data;

    private WebhookEndpointList() {
    }

    /**
     * The data.
     *
     * @return the data
     */
    public List<WebhookEndpoint> getData() {
        return data == null ? Collections.emptyList() : Collections.unmodifiableList(data);
    }

    @Override
    public String toString() {
        return "WebhookEndpointList{" + "data=" + data + "}";
    }
}
