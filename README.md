# Student Information System

## Project Overview
The Student Information System is a menu-driven Java console application developed to manage student records. It allows users to add, view, search, update, and delete student information.

This project demonstrates core Java programming concepts, object-oriented programming, collections, input validation, and exception handling.

## Features
- Add new student records.
- View all registered students.
- Search students by Student ID or Name.
- Update existing student details.
- Delete student records.
- Validate student age and grade.
- Prevent duplicate Student IDs.
- Handle invalid user inputs.
- Display student information in a formatted table.

## Technologies Used
- **Programming Language:** Java
- **IDE:** Eclipse IDE
- **Collection Framework:** ArrayList
- **Input:** Scanner
- **Exception Handling:** NumberFormatException

## Student Information
Each student record contains:
- Student ID
- Name
- Age
- Grade
- Contact

## Project Structure

```text
StudentInformationSystem/
│
├── src/
│   ├── Student.java
│   ├── StudentManager.java
│   ├── StudentInformationSystem.java
│   └── ValidationUtils.java
│
├── docs/
├── test_data/
├── screenshots/
└── README.md
```

## Requirements
- Java Development Kit (JDK 25 or compatible version)
- Eclipse IDE for Java Developers

## How to Run the Project

1. Install the JDK and Eclipse IDE.
2. Open Eclipse.
3. Import or open the StudentInformationSystem project.
4. Expand the `src` folder.
5. Open `StudentInformationSystem.java`.
6. Right-click the file.
7. Select **Run As → Java Application**.
8. Use the console menu to manage student records.

## Menu Options

1. Add New Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit

## Validation and Error Handling
- Student age must be greater than zero.
- Grade must be between 0 and 100.
- Student ID must be unique.
- Empty inputs are not accepted.
- Invalid numeric inputs are handled.
- Appropriate messages are displayed when a student is not found.

## Sample Student Records

| Student ID | Name | Age | Grade | Contact |
|---|---|---:|---:|---|
| S001 | John Doe | 20 | 85.50 | john@email.com |
| S002 | Jane Smith | 21 | 92.00 | jane@email.com |
| S003 | Bob Wilson | 19 | 78.50 | bob@email.com |

## Concepts Demonstrated
- Classes and Objects
- Encapsulation
- Constructors
- Getters and Setters
- ArrayList
- Methods
- Conditional Statements
- Loops
- Scanner Class
- Exception Handling
- Input Validation

## Data Storage
Student records are stored in an ArrayList during program execution. Records are temporary and are cleared when the application is closed. This version does not use a database or CSV file for permanent storage.

## Screenshots
Application execution screenshots are available in the `screenshots` folder.

## Author
Java Internship Project

## Conclusion
This project provides a simple way to manage student information while demonstrating fundamental Java and object-oriented programming concepts.# Student Information System

## Project Overview

The Student Information System is a Java-based application developed as part of The Developers Arena Java Internship.

The application provides a menu-driven interface to manage student records, calculate academic averages, generate individual performance reports and analyze overall class performance.

## Features

- Add new student records.
- View all student records in a formatted table.
- Search students by ID or name.
- Update student information and marks.
- Delete student records.
- Store Assignment, Midterm Exam and Final Exam marks separately.
- Calculate student averages automatically.
- Assign grades based on average marks.
- Generate individual student performance reports.
- Display class analytics, including class average and highest and lowest performers.
- Validate student details and marks.
- Handle invalid inputs.
- Save and load student records using CSV file storage.

## Technologies Used

- Programming Language: Java
- JDK: Java 25
- IDE: Eclipse
- Data Structures: ArrayList and arrays
- Input Handling: Scanner
- File Handling: Java I/O
- Data Storage: CSV

## Project Structure

```text
StudentInformationSystem/
|
|-- src/
|   |-- Student.java
|   |-- StudentInformationSystem.java
|   |-- StudentManager.java
|   |-- ValidationUtils.java
|   |-- StudentFileHandler.java
|
|-- docs/
|   |-- InstallationGuide.md
|   |-- UserManual.md
|   |-- CodeExplanation.md
|   |-- TestCases.md
|   |-- screenshots/
|
|-- test_data/
|   |-- sample_students.csv
|
|-- students.csv
|-- README.md
```

Note: `students.csv` is created in the application's working directory when student records are saved. Ensure the final project structure matches the files included in your repository.

## Installation and Setup

1. Install Java Development Kit (JDK 25 or a compatible version).
2. Install Eclipse IDE for Java Developers.
3. Open Eclipse and import the StudentInformationSystem project.
4. Ensure all Java source files are available in the `src` folder.
5. Open `StudentInformationSystem.java`.
6. Select Run As → Java Application.

For detailed instructions, refer to `docs/InstallationGuide.md`.

## How to Use

1. Run the application.
2. Select an option from the main menu.
3. Enter the requested student information and marks.
4. Use the available options to view, search, update or delete records.
5. Generate individual student performance reports.
6. View class analytics.
7. Select Exit to save records and close the application.

## Grade Calculation

The system calculates the average of three assessment categories:

- Assignment
- Midterm Exam
- Final Exam

**Formula:**

Average = (Assignment + Midterm Exam + Final Exam) / 3

### Grade Classification

| Average | Grade |
|---|---|
| 90–100 | A |
| 80–89.99 | B |
| 70–79.99 | C |
| 60–69.99 | D |
| 40–59.99 | E |
| Below 40 | F |

Students with an average of 40 or above receive PASS status. Others receive FAIL status.

## Validation

- Student age must be greater than zero.
- Marks must be between 0 and 100.
- Student name, ID and contact information cannot be empty.
- Duplicate student IDs are not allowed.
- Invalid numeric inputs are handled by the application.

## Data Storage

The application uses an ArrayList to manage student records during execution.

Student information is stored permanently in a CSV file named `students.csv`.

- Existing records are loaded when the application starts.
- Records are saved after adding, updating or deleting students.
- Records are saved again when the application exits.

## Project Documentation

The `docs/` folder contains:

- Installation Guide
- User Manual
- Code Explanation
- Test Cases
- Screenshots of application execution

## Project Deliverables

- Student class with encapsulation.
- Student management functionality.
- Menu-driven Java application.
- Grade calculation and classification.
- Individual performance reports.
- Class analytics.
- Input validation.
- CSV file persistence.
- Technical documentation and testing evidence.

## Internship Details

**Organization:** The Developers Arena

**Domain:** Java Developer Intern

**Project:** Student Information System