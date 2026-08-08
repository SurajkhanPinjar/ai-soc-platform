package io.aisoc.common.exception;

/**
 * Thrown when validation fails.
 */
public class ValidationException extends AISocException {

    public ValidationException(String message) {
        super(message);
    }

}