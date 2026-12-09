package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Why one message of a batch was refused.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class BatchError {
    @JsonProperty("code")
    private String code;
    @JsonProperty("message")
    private String message;
    @JsonProperty("field")
    private String field;

    private BatchError() {
    }

    /**
     * A stable code, like to_missing or rate_limited. Build on this.
     *
     * @return the code
     */
    public String getCode() {
        return code;
    }

    /**
     * What happened and what to do, in plain words.
     *
     * @return the message
     */
    public String getMessage() {
        return message;
    }

    /**
     * The request field at fault, when there is one.
     *
     * @return the field
     */
    public String getField() {
        return field;
    }

    @Override
    public String toString() {
        return "BatchError{" + "code=" + code + ", " + "message=" + message + ", " + "field=" + field + "}";
    }
}
