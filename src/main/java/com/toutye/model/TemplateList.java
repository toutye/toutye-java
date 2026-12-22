package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collections;
import java.util.List;

/**
 * Templates, newest first.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class TemplateList {
    @JsonProperty("data")
    private List<Template> data;
    @JsonProperty("hasMore")
    private boolean hasMore;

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

    /**
     * true when there is another page: ask again with before and beforeId set from the last item.
     *
     * @return the hasMore
     */
    public boolean hasMore() {
        return hasMore;
    }

    @Override
    public String toString() {
        return "TemplateList{" + "data=" + data + ", " + "hasMore=" + hasMore + "}";
    }
}
