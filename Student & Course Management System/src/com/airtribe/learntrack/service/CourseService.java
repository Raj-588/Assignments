package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;

/**
 * Manages Course catalog operations using in-memory ArrayList storage.
 */
public class CourseService {
    private final ArrayList<Course> courses = new ArrayList<>();

    /** Adds a course without a description (method overloading). */
    public Course addCourse(String courseName, int durationInWeeks) throws InvalidInputException {
        return addCourse(courseName, "", durationInWeeks);
    }

    public Course addCourse(String courseName, String description, int durationInWeeks)
            throws InvalidInputException {
        String validName = InputValidator.requireNonEmpty(courseName, "Course name");
        if (durationInWeeks <= 0) {
            throw new InvalidInputException("Duration in weeks must be greater than 0.");
        }
        String cleanDesc = description == null ? "" : description.trim();

        int id = IdGenerator.getNextCourseId();
        Course course = cleanDesc.isEmpty()
                ? new Course(id, validName, durationInWeeks)
                : new Course(id, validName, cleanDesc, durationInWeeks);
        courses.add(course);
        return course;
    }

    public Course findCourseById(int id) throws EntityNotFoundException {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        throw new EntityNotFoundException("Course not found with ID: " + id);
    }

    public ArrayList<Course> listCourses() {
        return new ArrayList<>(courses);
    }

    /** Lists either active-only courses or all courses (method overloading). */
    public ArrayList<Course> listCourses(boolean activeOnly) {
        if (!activeOnly) {
            return listCourses();
        }
        ArrayList<Course> activeCourses = new ArrayList<>();
        for (Course course : courses) {
            if (course.isActive()) {
                activeCourses.add(course);
            }
        }
        return activeCourses;
    }

    public Course updateCourse(int id, String courseName, String description, int durationInWeeks)
            throws EntityNotFoundException, InvalidInputException {
        Course course = findCourseById(id);
        course.setCourseName(InputValidator.requireNonEmpty(courseName, "Course name"));
        if (durationInWeeks <= 0) {
            throw new InvalidInputException("Duration in weeks must be greater than 0.");
        }
        course.setDurationInWeeks(durationInWeeks);
        if (description != null && !description.trim().isEmpty()) {
            course.setDescription(description.trim());
        }
        return course;
    }

    public void setCourseActive(int id, boolean active) throws EntityNotFoundException {
        Course course = findCourseById(id);
        course.setActive(active);
    }
}
