package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collections;
import java.util.Map;

/**
 * The data of a CampaignFinished.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class CampaignFinishedData {
    @JsonProperty("campaignId")
    private String campaignId;
    @JsonProperty("name")
    private String name;
    @JsonProperty("totals")
    private Map<String, Double> totals;
    @JsonProperty("costMicros")
    private long costMicros;

    private CampaignFinishedData() {
    }

    /**
     * The campaignId.
     *
     * @return the campaignId
     */
    public String getCampaignId() {
        return campaignId;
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
     * The totals.
     *
     * @return the totals
     */
    public Map<String, Double> getTotals() {
        return totals == null ? Collections.emptyMap() : Collections.unmodifiableMap(totals);
    }

    /**
     * The costMicros.
     *
     * @return the costMicros
     */
    public long getCostMicros() {
        return costMicros;
    }

    @Override
    public String toString() {
        return "CampaignFinishedData{" + "campaignId=" + campaignId + ", " + "name=" + name + ", " + "totals=" + totals + ", " + "costMicros=" + costMicros + "}";
    }
}
