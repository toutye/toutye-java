package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The data of a ContactErased.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class ContactErasedData {
    @JsonProperty("contactId")
    private String contactId;

    private ContactErasedData() {
    }

    /**
     * The contact. Erase your own copy of this person too.
     *
     * @return the contactId
     */
    public String getContactId() {
        return contactId;
    }

    @Override
    public String toString() {
        return "ContactErasedData{" + "contactId=" + contactId + "}";
    }
}
