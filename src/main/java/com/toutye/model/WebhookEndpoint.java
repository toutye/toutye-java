package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import java.util.Collections;
import java.util.List;

/**
 * An address of yours that receives events.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class WebhookEndpoint {
    @JsonProperty("id")
    private String id;
    @JsonProperty("accountId")
    private String accountId;
    @JsonProperty("url")
    private String url;
    @JsonProperty("mode")
    private String mode;
    @JsonProperty("events")
    private List<String> events;
    @JsonProperty("status")
    private String status;
    @JsonProperty("previousValidUntil")
    private Instant previousValidUntil;
    @JsonProperty("failingSince")
    private Instant failingSince;
    @JsonProperty("createdAt")
    private Instant createdAt;

    protected WebhookEndpoint() {
    }

    /**
     * The id.
     *
     * @return the id
     */
    public String getId() {
        return id;
    }

    /**
     * The accountId.
     *
     * @return the accountId
     */
    public String getAccountId() {
        return accountId;
    }

    /**
     * The url.
     *
     * @return the url
     */
    public String getUrl() {
        return url;
    }

    /**
     * live: it gets the events of your real numbers. test: those of the free trial.
     *
     * @return the mode
     */
    public String getMode() {
        return mode;
    }

    /**
     * The events it receives; "*" means all.
     *
     * @return the events
     */
    public List<String> getEvents() {
        return events == null ? Collections.emptyList() : Collections.unmodifiableList(events);
    }

    /**
     * unverified, active, paused or suspended.
     *
     * @return the status
     */
    public String getStatus() {
        return status;
    }

    /**
     * After a secret change, the old secret still signs until this time.
     *
     * @return the previousValidUntil
     */
    public Instant getPreviousValidUntil() {
        return previousValidUntil;
    }

    /**
     * Since when deliveries fail, while they do.
     *
     * @return the failingSince
     */
    public Instant getFailingSince() {
        return failingSince;
    }

    /**
     * When it was added.
     *
     * @return the createdAt
     */
    public Instant getCreatedAt() {
        return createdAt;
    }

    String fieldsString() {
        return "id=" + id + ", " + "accountId=" + accountId + ", " + "url=" + url + ", " + "mode=" + mode + ", " + "events=" + events + ", " + "status=" + status + ", " + "previousValidUntil=" + previousValidUntil + ", " + "failingSince=" + failingSince + ", " + "createdAt=" + createdAt;
    }

    @Override
    public String toString() {
        return "WebhookEndpoint{" + fieldsString() + "}";
    }
}
