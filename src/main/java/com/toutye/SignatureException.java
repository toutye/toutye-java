package com.toutye;

/**
 * A webhook delivery failed its signature check. Status 0, code {@code invalid_signature}.
 */
public class SignatureException extends ToutyeException {
    private static final long serialVersionUID = 1L;

    /** The code every signature error carries. */
    public static final String CODE = "invalid_signature";

    /**
     * Creates the exception.
     *
     * @param message what failed
     */
    public SignatureException(String message) {
        super(0, CODE, message, null, null, null);
    }
}
