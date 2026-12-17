# Code Explanation

## Student Information System

### 1. Introduction

The Student Information System is a menu-driven Java console application developed to manage student records.

The application allows users to add, view, search, update, and delete student information. It uses Java concepts such as classes, objects, encapsulation, ArrayList, methods, input validation, and exception handling.

### 2. Student.java

This class represents an individual student.

It contains the following private attributes:

- `name` – Stores the student's name.
- `age` – Stores the student's age.
- `grade` – Stores the student's grade.
- `studentId` – Stores the unique student identification number.
- `contact` – Stores the student's contact information.

Important methods:

- Constructor initializes student details.
- Getter methods retrieve private student attributes.
- Setter methods update student details.
- `displayInfo()` displays the student's information.

Encapsulation is implemented by declaring attributes private and providing public getter and setter methods.

### 3. ValidationUtils.java

This class contains methods for validating student information.

- `isValidAge()` checks whether the student's age is greater than zero.
- `isValidGrade()` checks whether the grade is between 0 and 100.

These methods help prevent invalid age and grade values from being entered.

### 4. StudentManager.java

This class manages student records using an ArrayList.

Important methods:

- `addStudent()` adds a new student and prevents duplicate student IDs.
- `viewAllStudents()` displays all registered students in a formatted table.
- `searchStudent()` searches for a student using their Student ID or name.
- `updateStudent()` modifies an existing student's details.
- `deleteStudent()` removes a student record using the Student ID.

The ArrayList allows student records to be stored dynamically during program execution.

### 5. StudentInformationSystem.java

This is the main class of the application.

It contains the `main()` method and provides an interactive menu using the Scanner class.

The menu includes:

1. Add New Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit

It also contains separate methods for each menu operation.

Input validation and exception handling are used to manage invalid user entries.

### 6. Input Validation and Error Handling

The application performs the following validations:

- Student name and other text inputs cannot be empty.
- Student age must be a positive number.
- Student grade must be between 0 and 100.
- Duplicate Student IDs are not accepted.
- Invalid numeric inputs are handled using `NumberFormatException`.
- Appropriate messages are displayed when a student is not found.

### 7. Data Structures and Storage

The application uses an `ArrayList<Student>` to store student objects.

An ArrayList allows records to be added and removed dynamically.

Student records are stored temporarily in memory. They are not saved permanently to a database or CSV file. Records are cleared when the application is closed.

### 8. Concepts and Technologies Used

- Java Programming
- Classes and Objects
- Encapsulation
- Constructors
- Getters and Setters
- ArrayList
- Methods
- Scanner Class
- Conditional Statements
- Loops
- Exception Handling
- Input Validation

### 9. Conclusion

The Student Information System demonstrates the practical use of fundamental Java programming and object-oriented programming concepts.

It provides a simple and interactive way to manage student records through a console-based application.