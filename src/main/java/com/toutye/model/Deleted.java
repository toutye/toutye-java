package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The item was deleted.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class Deleted {
    @JsonProperty("id")
    private String id;
    @JsonProperty("deleted")
    private boolean deleted;
    @JsonProperty("eventsNotSent")
    private int eventsNotSent;

    private Deleted() {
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
     * The deleted.
     *
     * @return the deleted
     */
    public boolean isDeleted() {
        return deleted;
    }

    /**
     * For a webhook endpoint: the waiting events it will not get. 0 for anything else.
     *
     * @return the eventsNotSent
     */
    public int getEventsNotSent() {
        return eventsNotSent;
    }

    @Override
    public String toString() {
        return "Deleted{" + "id=" + id + ", " + "deleted=" + deleted + ", " + "eventsNotSent=" + eventsNotSent + "}";
    }
}
