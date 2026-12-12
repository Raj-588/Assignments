# Design Notes

## 1. Why `ArrayList` Instead of Fixed Arrays?

In a Student & Course Management System, the number of students, courses, and enrollments grows dynamically as admins add records during a session. A standard Java array (e.g., `Student[]`) has a fixed capacity decided at creation time, which requires manual resizing and tracking a separate `count` variable.

Using `ArrayList<Student>`, `ArrayList<Course>`, and `ArrayList<Enrollment>` automatically resizes the underlying storage as records are added or removed, provides clear methods (`add`, `remove`, `isEmpty`, `size`), and supports clean enhanced `for-each` iteration without null-slot checks.

## 2. Where `static` Members Are Used and Why

- **`IdGenerator` (`studentIdCounter`, `trainerIdCounter`, `courseIdCounter`, `enrollmentIdCounter`):** Each counter is `private static int` because ID sequences belong to the system as a whole rather than to any single object instance. Making `getNextStudentId()`, `getNextCourseId()`, etc. `public static` lets services generate unique sequential IDs without instantiating `IdGenerator`.
- **`InputValidator` helper methods (`requireNonEmpty`, `parseInt`, `parsePositiveInt`, `validateOptionalEmail`):** Stateless validation rules do not depend on object state, so `static` methods provide clean, reusable checks across all services and the UI.
- **`Main` (`scanner`, `studentService`, `courseService`, `enrollmentService`, `trainers`):** Shared as `private static` fields so menu helper methods called from `main` interact with the same in-memory application state.

## 3. Where Inheritance Is Used and What We Gained

`Person` acts as the base class holding common identity fields (`id`, `firstName`, `lastName`, `email`) and shared behavior (`getDisplayName()`). Both `Student` and `Trainer` extend `Person`:

- **Constructor reuse via `super(...)`:** Subclasses delegate initialization of common person fields to `Person`, avoiding duplicate validation/assignment logic.
- **Polymorphism via `getDisplayName()`:** Both `Student` and `Trainer` override `getDisplayName()` with role-specific formatting. In `Main.showPeopleDirectory()`, an `ArrayList<Person>` holds both `Trainer` and `Student` instances, and calling `person.getDisplayName()` dispatches to each object's overridden implementation at runtime.
