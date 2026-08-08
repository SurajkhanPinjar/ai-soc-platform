package io.aisoc.common.exception;

/**
 * Base exception for AI SOC Platform.
 */
public class AISocException extends RuntimeException {

    public AISocException(String message) {
        super(message);
    }

    public AISocException(String message, Throwable cause) {
        super(message, cause);
    }

}