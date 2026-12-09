package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * An erase request, done within minutes.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class ContactErase {
    @JsonProperty("id")
    private String id;
    @JsonProperty("erase")
    private String erase;
    @JsonProperty("requestId")
    private String requestId;

    private ContactErase() {
    }

    /**
     * The contact's id.
     *
     * @return the id
     */
    public String getId() {
        return id;
    }

    /**
     * The erase.
     *
     * @return the erase
     */
    public String getErase() {
        return erase;
    }

    /**
     * The erase request's id.
     *
     * @return the requestId
     */
    public String getRequestId() {
        return requestId;
    }

    @Override
    public String toString() {
        return "ContactErase{" + "id=" + id + ", " + "erase=" + erase + ", " + "requestId=" + requestId + "}";
    }
}
