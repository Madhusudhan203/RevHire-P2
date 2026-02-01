package com.revhire.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

/**
 * Utility class for password hashing and verification.
 * Uses SHA-256 for basic security in the RevHire console application.
 */
public class PasswordUtil {

    /**
     * Hashes a plain-text password using SHA-256.
     * @param password The plain-text password to hash.
     * @return The Base64 encoded hashed password.
     */
    public static String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] encodedHash = digest.digest(password.getBytes());
            return Base64.getEncoder().encodeToString(encodedHash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error: Hashing algorithm not found.", e);
        }
    }

    /**
     * Verifies if a plain-text password matches a stored hashed password.
     * @param plainPassword The password entered by the user.
     * @param hashedPassword The hash stored in the database.
     * @return true if the passwords match, false otherwise.
     */
    public static boolean verifyPassword(String plainPassword, String hashedPassword) {
        String newHash = hashPassword(plainPassword);
        return newHash.equals(hashedPassword);
    }
}