package com.revhire.exception;

/**
 * Thrown when attempting to register with an email that already exists in the system.
 */
public class DuplicateEmailException extends BusinessException {

    public DuplicateEmailException(String email) {
        super(
                "DUPLICATE_EMAIL",
                "Email already registered: " + email,
                "This email is already registered. Please login or use a different email address."
        );
    }
}