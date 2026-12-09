package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collections;
import java.util.List;

/**
 * Your numbers.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class NumberList {
    @JsonProperty("data")
    private List<PhoneNumber> data;

    private NumberList() {
    }

    /**
     * The data.
     *
     * @return the data
     */
    public List<PhoneNumber> getData() {
        return data == null ? Collections.emptyList() : Collections.unmodifiableList(data);
    }

    @Override
    public String toString() {
        return "NumberList{" + "data=" + data + "}";
    }
}
