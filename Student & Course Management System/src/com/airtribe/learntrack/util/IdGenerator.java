package com.airtribe.learntrack.util;

/**
 * Utility class generating unique sequential IDs using static counters.
 */
public class IdGenerator {
    private static int studentIdCounter = 1000;
    private static int trainerIdCounter = 1500;
    private static int courseIdCounter = 2000;
    private static int enrollmentIdCounter = 3000;

    private IdGenerator() {
        // Prevent instantiation of utility class
    }

    public static int getNextStudentId() {
        return ++studentIdCounter;
    }

    public static int getNextTrainerId() {
        return ++trainerIdCounter;
    }

    public static int getNextCourseId() {
        return ++courseIdCounter;
    }

    public static int getNextEnrollmentId() {
        return ++enrollmentIdCounter;
    }
}
