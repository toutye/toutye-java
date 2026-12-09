package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collections;
import java.util.List;

/**
 * Events, newest first.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class EventList {
    @JsonProperty("data")
    private List<Event> data;

    private EventList() {
    }

    /**
     * The data.
     *
     * @return the data
     */
    public List<Event> getData() {
        return data == null ? Collections.emptyList() : Collections.unmodifiableList(data);
    }

    @Override
    public String toString() {
        return "EventList{" + "data=" + data + "}";
    }
}
