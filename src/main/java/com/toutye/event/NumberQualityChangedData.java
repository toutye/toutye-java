package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The data of a NumberQualityChanged.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class NumberQualityChangedData {
    @JsonProperty("numberId")
    private String numberId;
    @JsonProperty("phone")
    private String phone;
    @JsonProperty("quality")
    private String quality;
    @JsonProperty("previous")
    private String previous;
    @JsonProperty("messagingLimit")
    private String messagingLimit;
    @JsonProperty("event")
    private String event;

    private NumberQualityChangedData() {
    }

    /**
     * The numberId.
     *
     * @return the numberId
     */
    public String getNumberId() {
        return numberId;
    }

    /**
     * The phone.
     *
     * @return the phone
     */
    public String getPhone() {
        return phone;
    }

    /**
     * The quality.
     *
     * @return the quality
     */
    public String getQuality() {
        return quality;
    }

    /**
     * The rating before.
     *
     * @return the previous
     */
    public String getPrevious() {
        return previous;
    }

    /**
     * The messagingLimit.
     *
     * @return the messagingLimit
     */
    public String getMessagingLimit() {
        return messagingLimit;
    }

    /**
     * Meta's event.
     *
     * @return the event
     */
    public String getEvent() {
        return event;
    }

    @Override
    public String toString() {
        return "NumberQualityChangedData{" + "numberId=" + numberId + ", " + "phone=" + phone + ", " + "quality=" + quality + ", " + "previous=" + previous + ", " + "messagingLimit=" + messagingLimit + ", " + "event=" + event + "}";
    }
}
