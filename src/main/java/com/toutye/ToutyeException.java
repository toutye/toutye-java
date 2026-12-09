package com.toutye;

/**
 * An error from the Toutye API or from reaching it. Subclasses name the kind; any other
 * HTTP status (402, 413, ...) arrives as this class itself.
 */
public class ToutyeException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    private final int status;
    private final String code;
    private final String field;
    private final String requestId;

    /**
     * Creates the exception.
     *
     * @param status the HTTP status, 0 when there was no answer
     * @param code the API's error code
     * @param message the API's error message
     * @param field the field at fault, or null
     * @param requestId the request id, or null
     * @param cause the cause, or null
     */
    public ToutyeException(int status, String code, String message, String field, String requestId, Throwable cause) {
        super(message, cause);
        this.status = status;
        this.code = code;
        this.field = field;
        this.requestId = requestId;
    }

    /**
     * The HTTP status.
     *
     * @return the status, 0 when there was no answer (connection, signature, payload)
     */
    public int getStatus() {
        return status;
    }

    /**
     * The API's error code, such as {@code invalid_request} or {@code not_found}. Build on this.
     *
     * @return the code
     */
    public String getCode() {
        return code;
    }

    /**
     * The field at fault, when the API names one.
     *
     * @return the field, or null
     */
    public String getField() {
        return field;
    }

    /**
     * The X-Request-Id of the answer, when it carried one.
     *
     * @return the request id, or null
     */
    public String getRequestId() {
        return requestId;
    }
}
