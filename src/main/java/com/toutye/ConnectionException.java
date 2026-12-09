package com.toutye;

/**
 * Toutye could not be reached, or did not answer in time. Status 0, code {@code connection_error}.
 */
public class ConnectionException extends ToutyeException {
    private static final long serialVersionUID = 1L;

    /** The code every connection error carries. */
    public static final String CODE = "connection_error";

    /**
     * Creates the exception.
     *
     * @param message what went wrong
     * @param cause the cause, or null
     */
    public ConnectionException(String message, Throwable cause) {
        super(0, CODE, message, null, null, cause);
    }
}
