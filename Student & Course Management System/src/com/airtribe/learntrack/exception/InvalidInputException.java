package com.airtribe.learntrack.exception;

/**
 * Thrown when user input or domain parameters fail validation rules.
 */
public class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super(message);
    }
}
