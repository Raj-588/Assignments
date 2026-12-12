package com.airtribe.learntrack.entity;

/**
 * Represents a student enrolled in LearnTrack.
 * Demonstrates inheritance from Person and constructor overloading.
 */
public class Student extends Person {
    private String batch;
    private boolean active;

    public Student() {
        super();
        this.active = true;
    }

    /** Constructor without email (demonstrates constructor overloading). */
    public Student(int id, String firstName, String lastName, String batch) {
        super(id, firstName, lastName);
        this.batch = batch;
        this.active = true;
    }

    /** Full parameterized constructor with email. */
    public Student(int id, String firstName, String lastName, String email, String batch) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = true;
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String getDisplayName() {
        String statusText = active ? "Active" : "Inactive";
        return "[Student #" + getId() + "] " + super.getDisplayName()
                + " (Batch: " + batch + ", " + statusText + ")";
    }

    @Override
    public String toString() {
        String emailText = getEmail().isEmpty() ? "N/A" : getEmail();
        return String.format("ID: %d | Name: %s | Email: %s | Batch: %s | Status: %s",
                getId(), super.getDisplayName(), emailText, batch, active ? "Active" : "Inactive");
    }
}
