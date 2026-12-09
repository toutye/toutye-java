package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Why a message failed.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class MessageError {
    @JsonProperty("code")
    private String code;
    @JsonProperty("message")
    private String message;

    private MessageError() {
    }

    /**
     * The code.
     *
     * @return the code
     */
    public String getCode() {
        return code;
    }

    /**
     * The message.
     *
     * @return the message
     */
    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return "MessageError{" + "code=" + code + ", " + "message=" + message + "}";
    }
}
