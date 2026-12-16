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
=== Student List ===
Student{id='ST-2601', name='Amina Kassymova', major='Software Engineering', gpa=3.85, credits=32, honors=true}
Student{id='ST-2602', name='Daniyar Nurlanov', major='Computer Science', gpa=3.40, credits=28, honors=false}
Student{id='ST-2603', name='Alina Tulegenova', major='Cybersecurity', gpa=3.92, credits=36, honors=true}
Student{id='ST-2604', name='Dias Serikov', major='Data Science', gpa=3.15, credits=24, honors=false}
Student{id='ST-2605', name='Madina Bekova', major='Information Systems', gpa=3.60, credits=30, honors=true}
Error: Index 10 is out of bounds for course capacity 5.

=== Course Summary ===
Course{courseName='Object-Oriented Programming', instructor='Dr. Kairat Akhmetov', enrolled=5/5, averageGPA=3.58}
Course Average GPA: 3.58
Highest Credit Student in Course: Student{id='ST-2603', name='Alina Tulegenova', major='Cybersecurity', gpa=3.92, credits=36, honors=true}

=== Array Data Processing ===
Top GPA Student: Student{id='ST-2603', name='Alina Tulegenova', major='Cybersecurity', gpa=3.92, credits=36, honors=true}
Number of Honors Students (GPA >= 3.5): 3
Total Credits Earned Across All Students: 150

E. Reflection
Building this Student Management System reinforced how object-oriented design separates data representation from business logic. Structuring Student and Course as independent classes made the driver code in Main clean, modular, and easy to extend. One of the main challenges was handling edge cases safely—specifically preventing NullPointerException when iterating over partially filled Student[] arrays and validating array indices and GPA boundaries.

Encapsulation proved especially valuable because keeping fields private and routing updates through validated methods prevented invalid states (such as negative credits or out-of-range GPAs) from corrupting calculations. Overall, applying composition and strict access control demonstrated how OOP principles improve reliability and maintainability in Java applications.
