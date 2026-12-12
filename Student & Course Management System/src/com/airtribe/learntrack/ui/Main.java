package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.EnrollmentStatus;
import com.airtribe.learntrack.entity.Person;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Trainer;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Console-based menu UI for the LearnTrack Student & Course Management System.
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService =
            new EnrollmentService(studentService, courseService);
    private static final ArrayList<Trainer> trainers = new ArrayList<>();

    public static void main(String[] args) {
        seedSampleTrainers();
        System.out.println("=== Welcome to LearnTrack (Student & Course Management System) ===");

        boolean running = true;
        while (running) {
            printMainMenu();
            try {
                int choice = readInt("Choose an option: ");
                switch (choice) {
                    case 1:
                        handleStudentMenu();
                        break;
                    case 2:
                        handleCourseMenu();
                        break;
                    case 3:
                        handleEnrollmentMenu();
                        break;
                    case 4:
                        showPeopleDirectory();
                        break;
                    case 0:
                        running = false;
                        System.out.println("Exiting LearnTrack. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose between 0 and 4.");
                }
            } catch (InvalidInputException e) {
                System.out.println("Input Error: " + e.getMessage());
            }
        }
    }

    private static void seedSampleTrainers() {
        trainers.add(new Trainer(
                IdGenerator.getNextTrainerId(),
                "Ananya",
                "Sharma",
                "ananya.sharma@learntrack.dev",
                "Core Java & OOP"));
        trainers.add(new Trainer(
                IdGenerator.getNextTrainerId(),
                "Vikram",
                "Mehta",
                "Data Structures & Algorithms"));
    }

    private static void printMainMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. View People Directory (Polymorphism Demo)");
        System.out.println("0. Exit");
    }

    // -------------------- Student Menu --------------------

    private static void handleStudentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add New Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Deactivate Student");
            System.out.println("6. Activate Student");
            System.out.println("7. Remove Student");
            System.out.println("0. Back to Main Menu");

            try {
                int choice = readInt("Choose an option: ");
                switch (choice) {
                    case 1:
                        addStudentFlow();
                        break;
                    case 2:
                        viewStudentsFlow();
                        break;
                    case 3:
                        searchStudentFlow();
                        break;
                    case 4:
                        updateStudentFlow();
                        break;
                    case 5:
                        toggleStudentStatusFlow(false);
                        break;
                    case 6:
                        toggleStudentStatusFlow(true);
                        break;
                    case 7:
                        removeStudentFlow();
                        break;
                    case 0:
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid option. Please choose between 0 and 7.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addStudentFlow() throws InvalidInputException {
        String firstName = readLine("First name: ");
        String lastName = readLine("Last name: ");
        String email = readLine("Email (optional, press Enter to skip): ");
        String batch = readLine("Batch (e.g., Java-2026): ");

        Student created = email.trim().isEmpty()
                ? studentService.addStudent(firstName, lastName, batch)
                : studentService.addStudent(firstName, lastName, email, batch);
        System.out.println("Student added: " + created);
    }

    private static void viewStudentsFlow() {
        ArrayList<Student> students = studentService.listStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\nRegistered Students:");
        for (Student student : students) {
            System.out.println("  " + student);
        }
    }

    private static void searchStudentFlow() throws InvalidInputException, EntityNotFoundException {
        int id = readPositiveInt("Enter Student ID: ");
        Student student = studentService.findStudentById(id);
        System.out.println("Found: " + student);
    }

    private static void updateStudentFlow() throws InvalidInputException, EntityNotFoundException {
        int id = readPositiveInt("Enter Student ID to update: ");
        Student existing = studentService.findStudentById(id);
        System.out.println("Current details: " + existing);

        String firstName = readLine("New first name: ");
        String lastName = readLine("New last name: ");
        String email = readLine("New email (optional, press Enter to clear): ");
        String batch = readLine("New batch: ");

        Student updated = studentService.updateStudent(id, firstName, lastName, email, batch);
        System.out.println("Student updated: " + updated);
    }

    private static void toggleStudentStatusFlow(boolean activate)
            throws InvalidInputException, EntityNotFoundException {
        int id = readPositiveInt("Enter Student ID: ");
        if (activate) {
            studentService.activateStudent(id);
            System.out.println("Student " + id + " activated.");
        } else {
            studentService.deactivateStudent(id);
            System.out.println("Student " + id + " deactivated.");
        }
    }

    private static void removeStudentFlow() throws InvalidInputException, EntityNotFoundException {
        int id = readPositiveInt("Enter Student ID to remove: ");
        studentService.removeStudent(id);
        System.out.println("Student " + id + " removed.");
    }

    // -------------------- Course Menu --------------------

    private static void handleCourseMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Course Management ---");
            System.out.println("1. Add New Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Search Course by ID");
            System.out.println("4. Activate / Deactivate Course");
            System.out.println("0. Back to Main Menu");

            try {
                int choice = readInt("Choose an option: ");
                switch (choice) {
                    case 1:
                        addCourseFlow();
                        break;
                    case 2:
                        viewCoursesFlow();
                        break;
                    case 3:
                        searchCourseFlow();
                        break;
                    case 4:
                        toggleCourseStatusFlow();
                        break;
                    case 0:
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid option. Please choose between 0 and 4.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addCourseFlow() throws InvalidInputException {
        String name = readLine("Course name: ");
        String description = readLine("Description (optional, press Enter to skip): ");
        int duration = readPositiveInt("Duration in weeks: ");

        Course created = description.trim().isEmpty()
                ? courseService.addCourse(name, duration)
                : courseService.addCourse(name, description, duration);
        System.out.println("Course added: " + created);
    }

    private static void viewCoursesFlow() {
        ArrayList<Course> courses = courseService.listCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        System.out.println("\nAvailable Courses:");
        for (Course course : courses) {
            System.out.println("  " + course);
        }
    }

    private static void searchCourseFlow() throws InvalidInputException, EntityNotFoundException {
        int id = readPositiveInt("Enter Course ID: ");
        Course course = courseService.findCourseById(id);
        System.out.println("Found: " + course);
    }

    private static void toggleCourseStatusFlow() throws InvalidInputException, EntityNotFoundException {
        int id = readPositiveInt("Enter Course ID: ");
        Course course = courseService.findCourseById(id);
        boolean nextStatus = !course.isActive();
        courseService.setCourseActive(id, nextStatus);
        System.out.println("Course " + id + " is now " + (nextStatus ? "Active." : "Inactive."));
    }

    // -------------------- Enrollment Menu --------------------

    private static void handleEnrollmentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Enrollment Management ---");
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. View Enrollments for a Student");
            System.out.println("3. View All Enrollments");
            System.out.println("4. Mark Enrollment as Completed / Cancelled");
            System.out.println("0. Back to Main Menu");

            try {
                int choice = readInt("Choose an option: ");
                switch (choice) {
                    case 1:
                        enrollStudentFlow();
                        break;
                    case 2:
                        viewStudentEnrollmentsFlow();
                        break;
                    case 3:
                        viewAllEnrollmentsFlow();
                        break;
                    case 4:
                        updateEnrollmentStatusFlow();
                        break;
                    case 0:
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid option. Please choose between 0 and 4.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void enrollStudentFlow() throws InvalidInputException, EntityNotFoundException {
        int studentId = readPositiveInt("Enter Student ID: ");
        int courseId = readPositiveInt("Enter Course ID: ");
        Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
        System.out.println("Enrollment created: " + enrollment);
    }

    private static void viewStudentEnrollmentsFlow()
            throws InvalidInputException, EntityNotFoundException {
        int studentId = readPositiveInt("Enter Student ID: ");
        ArrayList<Enrollment> list = enrollmentService.getEnrollmentsByStudent(studentId);
        if (list.isEmpty()) {
            System.out.println("No enrollments found for Student ID " + studentId + ".");
            return;
        }
        System.out.println("\nEnrollments for Student ID " + studentId + ":");
        for (Enrollment enrollment : list) {
            System.out.println("  " + enrollment);
        }
    }

    private static void viewAllEnrollmentsFlow() {
        ArrayList<Enrollment> list = enrollmentService.listAllEnrollments();
        if (list.isEmpty()) {
            System.out.println("No enrollments recorded yet.");
            return;
        }
        System.out.println("\nAll Enrollments:");
        for (Enrollment enrollment : list) {
            System.out.println("  " + enrollment);
        }
    }

    private static void updateEnrollmentStatusFlow()
            throws InvalidInputException, EntityNotFoundException {
        int enrollmentId = readPositiveInt("Enter Enrollment ID: ");
        System.out.println("Select new status: 1. COMPLETED | 2. CANCELLED | 3. ACTIVE");
        int statusChoice = readInt("Status option: ");

        EnrollmentStatus newStatus;
        switch (statusChoice) {
            case 1:
                newStatus = EnrollmentStatus.COMPLETED;
                break;
            case 2:
                newStatus = EnrollmentStatus.CANCELLED;
                break;
            case 3:
                newStatus = EnrollmentStatus.ACTIVE;
                break;
            default:
                throw new InvalidInputException("Invalid status option. Choose 1, 2, or 3.");
        }

        Enrollment updated = enrollmentService.updateEnrollmentStatus(enrollmentId, newStatus);
        System.out.println("Updated enrollment: " + updated);
    }

    // -------------------- Polymorphism Demo --------------------

    private static void showPeopleDirectory() {
        ArrayList<Person> people = new ArrayList<>();
        people.addAll(trainers);
        people.addAll(studentService.listStudents());

        System.out.println("\n--- People Directory (Person Polymorphism) ---");
        for (Person person : people) {
            System.out.println("  " + person.getDisplayName());
        }
    }

    // -------------------- Input Helpers --------------------

    private static String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            System.out.println("\nInput ended. Exiting LearnTrack.");
            System.exit(0);
        }
        return scanner.nextLine();
    }

    private static int readInt(String prompt) throws InvalidInputException {
        String raw = readLine(prompt);
        return InputValidator.parseInt(raw, "Menu option");
    }

    private static int readPositiveInt(String prompt) throws InvalidInputException {
        String raw = readLine(prompt);
        return InputValidator.parsePositiveInt(raw, "Numeric input");
    }
}
