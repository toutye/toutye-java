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

    @Override
    public String toString() {
        return "Deleted{" + "id=" + id + ", " + "deleted=" + deleted + "}";
    }
}
