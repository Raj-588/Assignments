package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;

/**
 * Manages Student lifecycle and lookup operations using in-memory ArrayList storage.
 */
public class StudentService {
    private final ArrayList<Student> students = new ArrayList<>();

    /** Adds a student without an email address (method overloading). */
    public Student addStudent(String firstName, String lastName, String batch)
            throws InvalidInputException {
        return addStudent(firstName, lastName, "", batch);
    }

    /** Adds a student with an optional email address. */
    public Student addStudent(String firstName, String lastName, String email, String batch)
            throws InvalidInputException {
        String validFirst = InputValidator.requireNonEmpty(firstName, "First name");
        String validLast = InputValidator.requireNonEmpty(lastName, "Last name");
        String validEmail = InputValidator.validateOptionalEmail(email);
        String validBatch = InputValidator.requireNonEmpty(batch, "Batch");

        int id = IdGenerator.getNextStudentId();
        Student student = validEmail.isEmpty()
                ? new Student(id, validFirst, validLast, validBatch)
                : new Student(id, validFirst, validLast, validEmail, validBatch);
        students.add(student);
        return student;
    }

    public Student findStudentById(int id) throws EntityNotFoundException {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        throw new EntityNotFoundException("Student not found with ID: " + id);
    }

    public ArrayList<Student> listStudents() {
        return new ArrayList<>(students);
    }

    /** Lists either active-only students or all students (method overloading). */
    public ArrayList<Student> listStudents(boolean activeOnly) {
        if (!activeOnly) {
            return listStudents();
        }
        ArrayList<Student> activeStudents = new ArrayList<>();
        for (Student student : students) {
            if (student.isActive()) {
                activeStudents.add(student);
            }
        }
        return activeStudents;
    }

    public Student updateStudent(int id, String firstName, String lastName, String email, String batch)
            throws EntityNotFoundException, InvalidInputException {
        Student student = findStudentById(id);
        student.setFirstName(InputValidator.requireNonEmpty(firstName, "First name"));
        student.setLastName(InputValidator.requireNonEmpty(lastName, "Last name"));
        student.setEmail(InputValidator.validateOptionalEmail(email));
        student.setBatch(InputValidator.requireNonEmpty(batch, "Batch"));
        return student;
    }

    /** Updates only a student's batch (method overloading). */
    public Student updateStudent(int id, String batch)
            throws EntityNotFoundException, InvalidInputException {
        Student student = findStudentById(id);
        student.setBatch(InputValidator.requireNonEmpty(batch, "Batch"));
        return student;
    }

    public void deactivateStudent(int id) throws EntityNotFoundException {
        Student student = findStudentById(id);
        student.setActive(false);
    }

    public void activateStudent(int id) throws EntityNotFoundException {
        Student student = findStudentById(id);
        student.setActive(true);
    }

    public void removeStudent(int id) throws EntityNotFoundException {
        Student student = findStudentById(id);
        students.remove(student);
    }
}
