package com.toutye;

/**
 * The thing asked for does not exist (HTTP 404).
 */
public class NotFoundException extends ToutyeException {
    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception.
     *
     * @param status the HTTP status
     * @param code the API's error code
     * @param message the API's error message
     * @param field the field at fault, or null
     * @param requestId the request id, or null
     */
    public NotFoundException(int status, String code, String message, String field, String requestId) {
        super(status, code, message, field, requestId, null);
    }
}
