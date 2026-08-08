package io.aisoc.common.exception;

/**
 * Thrown when a requested resource
 * cannot be found.
 */
public class ResourceNotFoundException extends AISocException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

}