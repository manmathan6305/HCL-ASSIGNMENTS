package com.hcl.assignment6.exception;

/**
 * Thrown when attempting to create or update a student with a duplicate rollCode or email.
 */
public class DuplicateResourceException extends RuntimeException {

    public DuplicateResourceException(String message) {
        super(message);
    }
}
