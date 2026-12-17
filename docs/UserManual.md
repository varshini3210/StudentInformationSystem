# Student Information System - User Manual

## 1. Introduction

The Student Information System is a menu-driven Java console application used to manage student information.

It allows users to add, view, search, update, and delete student records.

## 2. System Requirements

- Java Development Kit (JDK 25 or a compatible version).
- Eclipse IDE for Java Developers.
- Windows, Linux, or macOS operating system.

## 3. Starting the Application

1. Open Eclipse IDE.
2. Open the StudentInformationSystem project.
3. Expand the `src` folder.
4. Open `StudentInformationSystem.java`.
5. Select Run As → Java Application.
6. The main menu appears in the Console.

## 4. Main Menu

The application provides the following options:

1. Add New Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit

## 5. Adding a Student

1. Select option 1.
2. Enter the Student ID.
3. Enter the student's name.
4. Enter the student's age.
5. Enter the student's grade.
6. Enter contact information.
7. The application validates the details and displays a confirmation message.

## 6. Viewing Students

Select option 2 to display all student records in a formatted table.

The table includes:

- Student ID
- Name
- Age
- Grade
- Contact

If no records are available, the application displays an appropriate message.

## 7. Searching Students

1. Select option 3.
2. Enter the Student ID or student's name.
3. The application searches for the matching record.
4. If a match is found, the student's information is displayed.

If no matching record exists, the application displays `Student not found!`.

## 8. Updating Students

1. Select option 4.
2. Enter the Student ID.
3. Enter the updated name.
4. Enter the updated age.
5. Enter the updated grade.
6. Enter the updated contact information.
7. The application updates the record and displays a confirmation message.

## 9. Deleting Students

1. Select option 5.
2. Enter the Student ID.
3. The application searches for the student.
4. If the record exists, it is deleted and a confirmation message is displayed.

## 10. Input Validation

The application performs the following validations:

- Age must be greater than zero.
- Grade must be between 0 and 100.
- Empty text inputs are not accepted.
- Duplicate Student IDs are not allowed.
- Invalid numeric inputs are handled using exception handling.
- Appropriate messages are displayed when a student is not found.

## 11. Data Storage

The application uses an `ArrayList<Student>` to manage student records during execution.

- Records can be added, viewed, searched, updated, and deleted while the application is running.
- Records are stored temporarily in memory.
- Records are not permanently saved to a file or database.
- All records are cleared when the application is closed.

## 12. Exiting the Application

Select option 6 to exit the application.

The application displays a thank-you message before closing.

## 13. Troubleshooting

- If the application does not run, verify the JDK configuration in Eclipse.
- If the main class does not run, check that `StudentInformationSystem.java` contains the `main()` method.
- If invalid details are entered, follow the displayed validation messages.
- If compilation errors appear, check the Java source files for errors.

## 14. Conclusion

The Student Information System provides a simple and interactive way to manage student records using Java programming and object-oriented programming concepts.