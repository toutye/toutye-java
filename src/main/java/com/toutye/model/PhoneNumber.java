package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A WhatsApp number of your account.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class PhoneNumber {
    @JsonProperty("id")
    private String id;
    @JsonProperty("phone")
    private String phone;
    @JsonProperty("displayName")
    private String displayName;
    @JsonProperty("kind")
    private String kind;
    @JsonProperty("status")
    private String status;
    @JsonProperty("qualityRating")
    private String qualityRating;
    @JsonProperty("messagingLimit")
    private String messagingLimit;
    @JsonProperty("newPeoplePerDay")
    private Integer newPeoplePerDay;
    @JsonProperty("newPeopleLeft")
    private Integer newPeopleLeft;
    @JsonProperty("limitKnown")
    private boolean limitKnown;
    @JsonProperty("paused")
    private boolean paused;

    private PhoneNumber() {
    }

    /**
     * Use it as from when you send.
     *
     * @return the id
     */
    public String getId() {
        return id;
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
     * The name people see on WhatsApp.
     *
     * @return the displayName
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * own (yours), managed (lent by Toutye) or sandbox (the shared free-trial number).
     *
     * @return the kind
     */
    public String getKind() {
        return kind;
    }

    /**
     * pending, code_sent, verified, registered, connected, disconnected or deregistered.
     *
     * @return the status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Meta's quality rating: GREEN, YELLOW, RED or UNKNOWN.
     *
     * @return the qualityRating
     */
    public String getQualityRating() {
        return qualityRating;
    }

    /**
     * Meta's limit on new conversations a day.
     *
     * @return the messagingLimit
     */
    public String getMessagingLimit() {
        return messagingLimit;
    }

    /**
     * Different people you may write to first in 24 hours; null without a limit.
     *
     * @return the newPeoplePerDay
     */
    public Integer getNewPeoplePerDay() {
        return newPeoplePerDay;
    }

    /**
     * How many of them are left now; null without a limit.
     *
     * @return the newPeopleLeft
     */
    public Integer getNewPeopleLeft() {
        return newPeopleLeft;
    }

    /**
     * false while Meta has not said the limit: the lowest one counts until then.
     *
     * @return the limitKnown
     */
    public boolean isLimitKnown() {
        return limitKnown;
    }

    /**
     * true while sending from this number is paused.
     *
     * @return the paused
     */
    public boolean isPaused() {
        return paused;
    }

    @Override
    public String toString() {
        return "PhoneNumber{" + "id=" + id + ", " + "phone=" + phone + ", " + "displayName=" + displayName + ", " + "kind=" + kind + ", " + "status=" + status + ", " + "qualityRating=" + qualityRating + ", " + "messagingLimit=" + messagingLimit + ", " + "newPeoplePerDay=" + newPeoplePerDay + ", " + "newPeopleLeft=" + newPeopleLeft + ", " + "limitKnown=" + limitKnown + ", " + "paused=" + paused + "}";
    }
}
