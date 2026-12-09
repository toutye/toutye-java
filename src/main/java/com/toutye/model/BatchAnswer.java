package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collections;
import java.util.List;

/**
 * What happened to each message of a batch.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class BatchAnswer {
    @JsonProperty("accepted")
    private int accepted;
    @JsonProperty("refused")
    private int refused;
    @JsonProperty("results")
    private List<BatchResult> results;

    private BatchAnswer() {
    }

    /**
     * How many messages were admitted.
     *
     * @return the accepted
     */
    public int getAccepted() {
        return accepted;
    }

    /**
     * How many were refused.
     *
     * @return the refused
     */
    public int getRefused() {
        return refused;
    }

    /**
     * One result per message, in the order sent.
     *
     * @return the results
     */
    public List<BatchResult> getResults() {
        return results == null ? Collections.emptyList() : Collections.unmodifiableList(results);
    }

    @Override
    public String toString() {
        return "BatchAnswer{" + "accepted=" + accepted + ", " + "refused=" + refused + ", " + "results=" + results + "}";
    }
}
