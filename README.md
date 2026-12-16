# Assignment-1-Object-Oriented-Student-Management-System
Duisenbiyeva Ayana , ST-2607

## A. Project Overview
This project implements a console-based **Student Management System** in Java using core Object-Oriented Programming (OOP) principles. The goal of the application is to model students and academic courses while practicing encapsulation, data hiding, object composition, and array processing.

The program integrates key Java fundamentals:
- **Classes and Objects:** Modeling real-world entities (`Student` and `Course`).
- **Encapsulation:** Restricting direct field access with `private` modifiers and validating state changes through getters, setters, and utility methods.
- **Composition:** Establishing a *has-a* relationship where a `Course` object manages an array of `Student` objects.
- **Arrays & Control Flow:** Iterating over object arrays using loops and conditionals to compute course and cohort statistics.

---

## B. Class Descriptions

### 1. `Student` Class
Represents an individual university student and encapsulates academic state:
- **Private Fields:**
  - `name` (`String`): Full name of the student.
  - `id` (`String`): Unique student identification number.
  - `major` (`String`): Student's academic program.
  - `gpa` (`double`): Current Grade Point Average (validated within `0.0` to `4.0`).
  - `credits` (`int`): Total earned academic credits (non-negative).
- **Constructor:** `Student(String name, String id, String major)` initializes personal details and sets default values `gpa = 0.0` and `credits = 0`.
- **Methods:**
  - Full set of getters and validated setters for all private fields.
  - `addCredits(int c)`: Safely increments earned credits when `c >= 0`.
  - `updateGPA(double newGPA)`: Updates GPA within valid bounds.
  - `isHonors()`: Returns `true` if `gpa >= 3.5`, otherwise `false`.
  - `toString()`: Returns a formatted summary of the student's attributes and honors status.

### 2. `Course` Class
Represents an academic course and demonstrates **composition** by containing an array of `Student` objects:
- **Private Fields:**
  - `courseName` (`String`): Title of the course.
  - `instructor` (`String`): Name of the course instructor.
  - `students` (`Student[]`): Fixed-size array storing enrolled `Student` instances.
- **Constructor:** `Course(String courseName, String instructor, int capacity)` initializes course metadata and allocates the `students` array.
- **Methods:**
  - `addStudent(Student s, int index)`: Validates array bounds and null references before placing a student into `students[index]`.
  - `courseAverageGPA()`: Computes the average GPA of all non-null enrolled students.
  - `highestCreditStudent()`: Finds and returns the enrolled `Student` with the highest number of earned credits.
  - `toString()`: Returns a summary containing course title, instructor, enrollment count, and average GPA.

### 3. `Main` Driver Class
Demonstrates system functionality by creating `Student` objects, updating their records, enrolling them into a `Course`, and executing static array-processing utilities (`getTopStudent`, `countHonors`, and `totalCredits`).

---

## C. Instructions to Compile and Run

1. Open a terminal and navigate to the `src` directory inside the repository:
   ```bash
   cd src
   javac *.java
   java Main

D. Screenshots
<img width="792" height="568" alt="output png" src="https://github.com/user-attachments/assets/58ffd275-a090-495a-ac3c-c94e102df74b" />

E. Reflection
Building this Student Management System reinforced how object-oriented design separates data representation from business logic. Structuring Student and Course as independent classes made the driver code in Main clean, modular, and easy to extend. One of the main challenges was handling edge cases safely—specifically preventing NullPointerException when iterating over partially filled Student[] arrays and validating array indices and GPA boundaries.

Encapsulation proved especially valuable because keeping fields private and routing updates through validated methods prevented invalid states (such as negative credits or out-of-range GPAs) from corrupting calculations. Overall, applying composition and strict access control demonstrated how OOP principles improve reliability and maintainability in Java applications.
