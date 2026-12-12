# LearnTrack — Student & Course Management System

LearnTrack is a console-based Student, Course, and Enrollment management application written in Core Java. It demonstrates OOP fundamentals (encapsulation, inheritance, polymorphism, constructor/method overloading), `ArrayList` collections, `static` utilities, layered package separation (`entity`, `service`, `util`, `exception`, `ui`), and custom exception handling.

## Project Structure

```text
Student & Course Management System/
├── README.md
├── docs/
│   ├── Design_Notes.md
│   ├── JVM_Basics.md
│   └── Setup_Instructions.md
└── src/
    └── com/airtribe/learntrack/
        ├── entity/
        │   ├── Person.java
        │   ├── Student.java
        │   ├── Trainer.java
        │   ├── Course.java
        │   ├── Enrollment.java
        │   └── EnrollmentStatus.java
        ├── exception/
        │   ├── EntityNotFoundException.java
        │   └── InvalidInputException.java
        ├── service/
        │   ├── StudentService.java
        │   ├── CourseService.java
        │   └── EnrollmentService.java
        ├── util/
        │   ├── IdGenerator.java
        │   └── InputValidator.java
        └── ui/
            └── Main.java
```

## Class Diagram

```mermaid
classDiagram
    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +getDisplayName() String
    }

    class Student {
        -String batch
        -boolean active
        +getDisplayName() String
    }

    class Trainer {
        -String specialization
        -boolean active
        +getDisplayName() String
    }

    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
    }

    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -String enrollmentDate
        -EnrollmentStatus status
    }

    class EnrollmentStatus {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELLED
    }

    class StudentService {
        -ArrayList~Student~ students
        +addStudent(firstName, lastName, batch) Student
        +addStudent(firstName, lastName, email, batch) Student
        +findStudentById(id) Student
        +listStudents() ArrayList~Student~
        +updateStudent(id, firstName, lastName, email, batch) Student
        +deactivateStudent(id) void
        +removeStudent(id) void
    }

    class CourseService {
        -ArrayList~Course~ courses
        +addCourse(courseName, durationInWeeks) Course
        +addCourse(courseName, description, durationInWeeks) Course
        +findCourseById(id) Course
        +listCourses() ArrayList~Course~
        +setCourseActive(id, active) void
    }

    class EnrollmentService {
        -ArrayList~Enrollment~ enrollments
        -StudentService studentService
        -CourseService courseService
        +enrollStudent(studentId, courseId) Enrollment
        +getEnrollmentsByStudent(studentId) ArrayList~Enrollment~
        +updateEnrollmentStatus(enrollmentId, status) Enrollment
    }

    class IdGenerator {
        -int studentIdCounter$
        -int trainerIdCounter$
        -int courseIdCounter$
        -int enrollmentIdCounter$
        +getNextStudentId()$ int
        +getNextTrainerId()$ int
        +getNextCourseId()$ int
        +getNextEnrollmentId()$ int
    }

    class InputValidator {
        +requireNonEmpty(value, fieldName)$ String
        +parseInt(raw, fieldName)$ int
        +parsePositiveInt(raw, fieldName)$ int
        +validateOptionalEmail(email)$ String
    }

    class EntityNotFoundException {
        <<exception>>
    }

    class InvalidInputException {
        <<exception>>
    }

    class Main {
        +main(args)$ void
    }

    Person <|-- Student : extends
    Person <|-- Trainer : extends
    Enrollment --> EnrollmentStatus : uses
    Enrollment ..> Student : references studentId
    Enrollment ..> Course : references courseId

    StudentService "1" o-- "*" Student : manages
    CourseService "1" o-- "*" Course : manages
    EnrollmentService "1" o-- "*" Enrollment : manages
    EnrollmentService --> StudentService : validates student
    EnrollmentService --> CourseService : validates course

    StudentService ..> IdGenerator : generates IDs
    CourseService ..> IdGenerator : generates IDs
    EnrollmentService ..> IdGenerator : generates IDs
    StudentService ..> InputValidator : validates input
    CourseService ..> InputValidator : validates input

    StudentService ..> EntityNotFoundException : throws
    CourseService ..> EntityNotFoundException : throws
    EnrollmentService ..> EntityNotFoundException : throws
    StudentService ..> InvalidInputException : throws
    CourseService ..> InvalidInputException : throws
    EnrollmentService ..> InvalidInputException : throws

    Main --> StudentService : calls
    Main --> CourseService : calls
    Main --> EnrollmentService : calls
    Main --> Trainer : displays
    Main ..> InputValidator : parses input
```

## Features

- **Student Management:** Add students (with or without email), list all students, search by ID, update details, activate/deactivate, or remove a student.
- **Course Management:** Add courses (with optional description), list all courses, search by ID, and activate/deactivate courses.
- **Enrollment Management:** Enroll active students in active courses (preventing duplicate active enrollments), list enrollments by student or globally, and update enrollment status (`ACTIVE`, `COMPLETED`, `CANCELLED`).
- **People Directory:** Displays both `Trainer` and `Student` records through `Person` references to demonstrate runtime polymorphism via `getDisplayName()`.
- **Graceful Error Handling:** Catches invalid menu inputs (`InvalidInputException`) and missing IDs (`EntityNotFoundException`) without crashing.

## How to Compile and Run

From the `Student & Course Management System` directory:

```bash
mkdir -p out
javac -d out src/com/airtribe/learntrack/exception/*.java \
  src/com/airtribe/learntrack/util/*.java \
  src/com/airtribe/learntrack/entity/*.java \
  src/com/airtribe/learntrack/service/*.java \
  src/com/airtribe/learntrack/ui/*.java
java -cp out com.airtribe.learntrack.ui.Main
```

> Note: Remember to ignore or clean `out/` (or compile into `/tmp/learntrack-out`) if you don't want compiled `.class` files in the workspace. (`.gitignore` already ignores `*.class`.)

## Documentation

- [Setup Instructions](docs/Setup_Instructions.md)
- [JVM Basics](docs/JVM_Basics.md)
- [Design Notes](docs/Design_Notes.md)
