package com.airtribe.learntrack.entity;

/**
 * Represents a course trainer in LearnTrack.
 * Demonstrates inheritance and polymorphic getDisplayName() behavior alongside Student.
 */
public class Trainer extends Person {
    private String specialization;
    private boolean active;

    public Trainer() {
        super();
        this.active = true;
    }

    public Trainer(int id, String firstName, String lastName, String specialization) {
        super(id, firstName, lastName);
        this.specialization = specialization;
        this.active = true;
    }

    public Trainer(int id, String firstName, String lastName, String email, String specialization) {
        super(id, firstName, lastName, email);
        this.specialization = specialization;
        this.active = true;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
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
        return "[Trainer #" + getId() + "] " + super.getDisplayName()
                + " (Specialization: " + specialization + ", " + statusText + ")";
    }

    @Override
    public String toString() {
        String emailText = getEmail().isEmpty() ? "N/A" : getEmail();
        return String.format("ID: %d | Name: %s | Email: %s | Specialization: %s | Status: %s",
                getId(), super.getDisplayName(), emailText, specialization, active ? "Active" : "Inactive");
    }
}
