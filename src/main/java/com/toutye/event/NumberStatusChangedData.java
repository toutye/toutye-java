package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The data of a NumberStatusChanged.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class NumberStatusChangedData {
    @JsonProperty("numberId")
    private String numberId;
    @JsonProperty("phone")
    private String phone;
    @JsonProperty("status")
    private String status;
    @JsonProperty("event")
    private String event;
    @JsonProperty("name")
    private String name;

    private NumberStatusChangedData() {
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
     * The number's state now: connected, disconnected, deregistered, paused or another Meta state.
     *
     * @return the status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Meta's event, or name_approved / name_rejected for a display name decision.
     *
     * @return the event
     */
    public String getEvent() {
        return event;
    }

    /**
     * The display name asked for, on a name decision.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "NumberStatusChangedData{" + "numberId=" + numberId + ", " + "phone=" + phone + ", " + "status=" + status + ", " + "event=" + event + ", " + "name=" + name + "}";
    }
}
