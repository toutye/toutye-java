package com.toutye;

import java.time.Duration;
import java.util.Optional;

/**
 * Too many requests for this key (HTTP 429).
 */
public class RateLimitException extends ToutyeException {
    private static final long serialVersionUID = 1L;

    private final Duration retryAfter;

    /**
     * Creates the exception.
     *
     * @param status the HTTP status
     * @param code the API's error code
     * @param message the API's error message
     * @param field the field at fault, or null
     * @param requestId the request id, or null
     * @param retryAfter the Retry-After wait, or null
     */
    public RateLimitException(int status, String code, String message, String field, String requestId, Duration retryAfter) {
        super(status, code, message, field, requestId, null);
        this.retryAfter = retryAfter;
    }

    /**
     * How long to wait before trying again, from the Retry-After header.
     *
     * @return the wait, or empty when the answer gave none
     */
    public Optional<Duration> getRetryAfter() {
        return Optional.ofNullable(retryAfter);
    }
}
