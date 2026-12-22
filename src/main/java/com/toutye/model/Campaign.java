package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * A template sent to many contacts.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class Campaign {
    @JsonProperty("id")
    private String id;
    @JsonProperty("name")
    private String name;
    @JsonProperty("numberId")
    private String numberId;
    @JsonProperty("versions")
    private List<CampaignVersion> versions;
    @JsonProperty("audience")
    private CampaignAudience audience;
    @JsonProperty("status")
    private String status;
    @JsonProperty("stopReason")
    private String stopReason;
    @JsonProperty("scheduledAt")
    private Instant scheduledAt;
    @JsonProperty("ratePerMinute")
    private Integer ratePerMinute;
    @JsonProperty("totals")
    private Map<String, Double> totals;
    @JsonProperty("costMicros")
    private long costMicros;
    @JsonProperty("startedAt")
    private Instant startedAt;
    @JsonProperty("endedAt")
    private Instant endedAt;
    @JsonProperty("createdAt")
    private Instant createdAt;

    private Campaign() {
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
     * The name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * The number that sends.
     *
     * @return the numberId
     */
    public String getNumberId() {
        return numberId;
    }

    /**
     * The message, or its A/B versions.
     *
     * @return the versions
     */
    public List<CampaignVersion> getVersions() {
        return versions == null ? Collections.emptyList() : Collections.unmodifiableList(versions);
    }

    /**
     * Who it goes to.
     *
     * @return the audience
     */
    public CampaignAudience getAudience() {
        return audience;
    }

    /**
     * draft, scheduled, running, paused, done or cancelled.
     *
     * @return the status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Why it paused by itself, like wallet_empty; null when it did not.
     *
     * @return the stopReason
     */
    public String getStopReason() {
        return stopReason;
    }

    /**
     * When it starts, when scheduled.
     *
     * @return the scheduledAt
     */
    public Instant getScheduledAt() {
        return scheduledAt;
    }

    /**
     * Messages a minute; null follows the number's own pace.
     *
     * @return the ratePerMinute
     */
    public Integer getRatePerMinute() {
        return ratePerMinute;
    }

    /**
     * Counts of people: waiting, sent, delivered, read, replied, failed, ... A list gives them as they were
     * when the sending ended; the campaign itself, as they are now.
     *
     * @return the totals
     */
    public Map<String, Double> getTotals() {
        return totals == null ? Collections.emptyMap() : Collections.unmodifiableMap(totals);
    }

    /**
     * What it cost so far, in micros of your wallet currency.
     *
     * @return the costMicros
     */
    public long getCostMicros() {
        return costMicros;
    }

    /**
     * When it started sending.
     *
     * @return the startedAt
     */
    public Instant getStartedAt() {
        return startedAt;
    }

    /**
     * When it finished or was cancelled.
     *
     * @return the endedAt
     */
    public Instant getEndedAt() {
        return endedAt;
    }

    /**
     * When it was created.
     *
     * @return the createdAt
     */
    public Instant getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "Campaign{" + "id=" + id + ", " + "name=" + name + ", " + "numberId=" + numberId + ", " + "versions=" + versions + ", " + "audience=" + audience + ", " + "status=" + status + ", " + "stopReason=" + stopReason + ", " + "scheduledAt=" + scheduledAt + ", " + "ratePerMinute=" + ratePerMinute + ", " + "totals=" + totals + ", " + "costMicros=" + costMicros + ", " + "startedAt=" + startedAt + ", " + "endedAt=" + endedAt + ", " + "createdAt=" + createdAt + "}";
    }
}
