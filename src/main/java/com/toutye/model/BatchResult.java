package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The outcome of one message of a batch.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class BatchResult {
    @JsonProperty("index")
    private int index;
    @JsonProperty("ok")
    private boolean ok;
    @JsonProperty("message")
    private Message message;
    @JsonProperty("error")
    private BatchError error;

    private BatchResult() {
    }

    /**
     * The message's position in the batch, from 0.
     *
     * @return the index
     */
    public int getIndex() {
        return index;
    }

    /**
     * True when the message was accepted.
     *
     * @return the ok
     */
    public boolean isOk() {
        return ok;
    }

    /**
     * The accepted message; null when refused.
     *
     * @return the message
     */
    public Message getMessage() {
        return message;
    }

    /**
     * Why it was refused; null when accepted.
     *
     * @return the error
     */
    public BatchError getError() {
        return error;
    }

    @Override
    public String toString() {
        return "BatchResult{" + "index=" + index + ", " + "ok=" + ok + ", " + "message=" + message + ", " + "error=" + error + "}";
    }
}
