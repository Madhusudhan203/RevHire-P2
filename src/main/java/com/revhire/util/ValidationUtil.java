package com.revhire.util;

import java.util.regex.Pattern;

/**
 * Utility class for validating user input across the RevHire application.
 */
public class ValidationUtil {

    // Regex for basic email validation
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(.+)$";

    // Regex for password: at least 8 characters, one letter, and one number
    private static final String PASSWORD_REGEX = "^(?=.*[A-Za-z])(?=.*\\d).{8,}$";

    /**
     * Validates if the provided email matches the standard format.
     */
    public static boolean isValidEmail(String email) {
        if (email == null) return false;
        return Pattern.compile(EMAIL_REGEX).matcher(email).matches();
    }

    /**
     * Validates password strength.
     * Must be at least 8 characters long and contain both letters and numbers.
     */
    public static boolean isStrongPassword(String password) {
        if (password == null) return false;
        return Pattern.compile(PASSWORD_REGEX).matcher(password).matches();
    }

    /**
     * Validates if a string is not null and not empty after trimming.
     */
    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    /**
     * Validates if a salary range is logical (min is not greater than max).
     */
    public static boolean isValidSalaryRange(int min, int max) {
        return min >= 0 && max >= min;
    }
}