package com.revhire.exception;

/**
 * Thrown when login credentials (email or password) are incorrect or invalid.
 * Inherits from BusinessException to provide consistent error handling in the UI.
 */
public class InvalidCredentialsException extends BusinessException {

    public InvalidCredentialsException() {
        super(
                "INVALID_CREDENTIALS",
                "Invalid email or password provided during login attempt.",
                "The email or password you entered is incorrect. Please try again."
        );
    }
}