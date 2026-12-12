package com.airtribe.learntrack.exception;

/**
 * Thrown when a requested entity (Student, Course, or Enrollment) cannot be found.
 */
public class EntityNotFoundException extends Exception {
    public EntityNotFoundException(String message) {
        super(message);
    }
}
