# Employee Payroll System (Inheritance and Polymorphism)

A small payroll system with a base `Employee` class and two subclasses, `FullTimeEmployee` and `PartTimeEmployee`. Each subclass calls the parent constructor with `super(...)` and overrides `calculatePay()` with its own pay rule. `FullTimeEmployee` also overloads `displayInfo()`. `Main` keeps both employees in an `Employee[]` array, and the loop shows polymorphism at work.

## Task

### Problem statement

Design a simple Employee payroll system using inheritance, constructor chaining with `super`, method overriding, and method overloading.

### Requirements

1. Create a base class `Employee` with:
   - private fields: `name` (String), `id` (int), `baseSalary` (double)
   - a constructor that takes all 3 fields
   - a method `calculatePay()` that returns the `baseSalary`
   - a method `displayInfo()` that prints name, id, and calculated pay
2. Create a subclass `FullTimeEmployee extends Employee` with:
   - an extra field: `bonus` (double)
   - a constructor that takes name, id, baseSalary, and bonus (use `super()` to call the parent constructor)
   - an override of `calculatePay()` that returns `baseSalary + bonus`
3. Create a subclass `PartTimeEmployee extends Employee` with:
   - extra fields: `hoursWorked` (int), `hourlyRate` (double)
   - a constructor that takes name, id, hoursWorked, and hourlyRate (pass 0 as baseSalary to `super`)
   - an override of `calculatePay()` that returns `hoursWorked * hourlyRate`
4. In `FullTimeEmployee`, overload `displayInfo()`:
   - `displayInfo()` takes no arguments and prints everything, including the bonus
   - `displayInfo(boolean showBonus)` hides the bonus line if `showBonus` is false
5. In a `Main` class:
   - create one `FullTimeEmployee` and one `PartTimeEmployee`
   - store both in an `Employee[]` array
   - loop through the array and call `displayInfo()` to observe polymorphism

### Expected output

```
=== Employee Details ===
Name: Rahul | ID: 101
Total Pay: 85000.0

Name: Priya | ID: 102
Total Pay: 12000.0
```

## Files

| File | What it is |
|---|---|
| `Employee.java` | The base class: three private fields, a constructor taking all three, getters, `calculatePay()` and `displayInfo()` |
| `FullTimeEmployee.java` | Adds `bonus`, calls `super(name, id, baseSalary)`, overrides `calculatePay()` and `displayInfo()`, and overloads `displayInfo(boolean)` |
| `PartTimeEmployee.java` | Adds `hoursWorked` and `hourlyRate`, calls `super(name, id, 0)` and overrides `calculatePay()` |
| `Main.java` | Rahul (full-time, 75000 base + 10000 bonus) and Priya (part-time, 120 hours at 100.0) in an `Employee[]` loop, then both versions of the overloaded method |
| `output.txt` | What `java Main` prints |

## How to run

```
javac *.java
java Main
```

It needs only a standard JDK.

## How it works

- **Constructor chaining.** `FullTimeEmployee` passes `name`, `id` and `baseSalary` up with `super(name, id, baseSalary)`. `PartTimeEmployee` passes `super(name, id, 0)` because part-time staff are paid by the hour. `super(...)` has to be the first line of the constructor, so the parent's fields are set before the subclass sets its own.
- **Private fields and getters.** `baseSalary` is `private` in `Employee`, so `FullTimeEmployee` cannot read it directly. It calls `getBaseSalary()` instead: `getBaseSalary() + bonus`.
- **Overriding.** Each class has its own `calculatePay()`. `Employee.displayInfo()` calls `calculatePay()`, and Java picks the version that belongs to the actual object at run time, not the declared type. That is why the same `displayInfo()` prints 85000.0 for Rahul and 12000.0 for Priya.
- **Polymorphism.** The array is declared `Employee[]`, but it holds a `FullTimeEmployee` and a `PartTimeEmployee`. The loop calls `employees[i].displayInfo()` the same way for both, and each object runs its own methods.
- **Overloading.** `displayInfo()` and `displayInfo(boolean showBonus)` share a name but take different parameters, and the compiler chooses one by the arguments. The no-argument version just calls `displayInfo(true)`, and `displayInfo(boolean)` reuses `super.displayInfo()` for the name, ID and pay lines.
- **Why the overload is called on `rahul`, not the array.** `displayInfo(boolean)` exists only in `FullTimeEmployee`. The compiler checks the declared type, so `employees[0].displayInfo(false)` does not compile, because `Employee` has no such method. It has to be called through a `FullTimeEmployee` variable.

## A note on the expected output

The brief contradicts itself. Requirement 4 says the no-argument `displayInfo()` in `FullTimeEmployee` prints everything *including the bonus*, but the expected output has no bonus line for Rahul. This solution follows the requirement, so the loop prints `Bonus: 10000.0` under Rahul's total pay. `rahul.displayInfo(false)` prints exactly the lines shown in the expected output.
