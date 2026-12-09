package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code campaign.finished} event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class CampaignFinishedEvent extends WebhookEvent {
    /** The event type this class carries. */
    public static final String TYPE = "campaign.finished";

    @JsonProperty("data")
    private CampaignFinishedData data;

    private CampaignFinishedEvent() {
    }

    /**
     * What happened.
     *
     * @return the event data
     */
    public CampaignFinishedData getData() {
        return data;
    }

    @Override
    public String toString() {
        return "CampaignFinishedEvent{" + fieldsString() + ", data=" + data + "}";
    }
}
