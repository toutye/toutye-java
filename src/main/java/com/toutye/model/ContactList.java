package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collections;
import java.util.List;

/**
 * Contacts, newest first.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class ContactList {
    @JsonProperty("data")
    private List<Contact> data;

    private ContactList() {
    }

    /**
     * The data.
     *
     * @return the data
     */
    public List<Contact> getData() {
        return data == null ? Collections.emptyList() : Collections.unmodifiableList(data);
    }

    @Override
    public String toString() {
        return "ContactList{" + "data=" + data + "}";
    }
}
