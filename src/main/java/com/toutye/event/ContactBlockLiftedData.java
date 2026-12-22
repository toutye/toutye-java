package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The data of a ContactBlockLifted.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class ContactBlockLiftedData {
    @JsonProperty("contactId")
    private String contactId;
    @JsonProperty("phone")
    private String phone;
    @JsonProperty("source")
    private String source;
    @JsonProperty("consent")
    private String consent;

    private ContactBlockLiftedData() {
    }

    /**
     * The contact whose “Do not message” your team lifted.
     *
     * @return the contactId
     */
    public String getContactId() {
        return contactId;
    }

    /**
     * The phone; null when the person shares none.
     *
     * @return the phone
     */
    public String getPhone() {
        return phone;
    }

    /**
     * console or api: where it was lifted.
     *
     * @return the source
     */
    public String getSource() {
        return source;
    }

    /**
     * granted, or unknown: they must agree again before marketing.
     *
     * @return the consent
     */
    public String getConsent() {
        return consent;
    }

    @Override
    public String toString() {
        return "ContactBlockLiftedData{" + "contactId=" + contactId + ", " + "phone=" + phone + ", " + "source=" + source + ", " + "consent=" + consent + "}";
    }
}
