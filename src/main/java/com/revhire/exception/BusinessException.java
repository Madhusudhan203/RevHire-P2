package com.revhire.exception;

/**
 * Base class for all business exceptions in the RevHire application.
 * Business exceptions represent violations of business rules or constraints.
 */
public class BusinessException extends RuntimeException {

    private final String errorCode;
    private final String userMessage;

    public BusinessException(String message) {
        super(message);
        this.errorCode = "BUSINESS_ERROR";
        this.userMessage = message;
    }

    public BusinessException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
        this.userMessage = message;
    }

    public BusinessException(String errorCode, String message, String userMessage) {
        super(message);
        this.errorCode = errorCode;
        this.userMessage = userMessage;
    }

    public BusinessException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = "BUSINESS_ERROR";
        this.userMessage = message;
    }

    public String getErrorCode() {
        return errorCode;
    }

    /**
     * Get a user-friendly message suitable for display in the Console UI.
     */
    public String getUserMessage() {
        return userMessage;
    }
}