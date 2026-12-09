package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collections;
import java.util.List;

/**
 * Templates, last changed first.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class TemplateList {
    @JsonProperty("data")
    private List<Template> data;

    private TemplateList() {
    }

    /**
     * The data.
     *
     * @return the data
     */
    public List<Template> getData() {
        return data == null ? Collections.emptyList() : Collections.unmodifiableList(data);
    }

    @Override
    public String toString() {
        return "TemplateList{" + "data=" + data + "}";
    }
}
