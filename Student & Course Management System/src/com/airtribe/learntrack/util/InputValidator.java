package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

/**
 * Helper methods for validating strings, numbers, and email addresses.
 */
public class InputValidator {
    private InputValidator() {
        // Prevent instantiation of utility class
    }

    public static String requireNonEmpty(String value, String fieldName) throws InvalidInputException {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidInputException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }

    public static int parsePositiveInt(String raw, String fieldName) throws InvalidInputException {
        int value = parseInt(raw, fieldName);
        if (value <= 0) {
            throw new InvalidInputException(fieldName + " must be greater than 0.");
        }
        return value;
    }

    public static int parseInt(String raw, String fieldName) throws InvalidInputException {
        try {
            return Integer.parseInt(requireNonEmpty(raw, fieldName));
        } catch (NumberFormatException e) {
            throw new InvalidInputException(fieldName + " must be a valid whole number.");
        }
    }

    public static String validateOptionalEmail(String email) throws InvalidInputException {
        if (email == null || email.trim().isEmpty()) {
            return "";
        }
        String trimmed = email.trim();
        if (!isBasicEmailFormat(trimmed)) {
            throw new InvalidInputException("Invalid email format: " + trimmed);
        }
        return trimmed;
    }

    // Package-private helper demonstrating default access within com.airtribe.learntrack.util
    static boolean isBasicEmailFormat(String email) {
        int atIndex = email.indexOf('@');
        int dotIndex = email.lastIndexOf('.');
        return atIndex > 0 && dotIndex > atIndex + 1 && dotIndex < email.length() - 1;
    }
}
