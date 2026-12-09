package com.toutye.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Why a message failed, in a message.failed event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class MessageFailedError {
    @JsonProperty("code")
    private String code;
    @JsonProperty("message")
    private String message;

    private MessageFailedError() {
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
        return "MessageFailedError{" + "code=" + code + ", " + "message=" + message + "}";
    }
}
