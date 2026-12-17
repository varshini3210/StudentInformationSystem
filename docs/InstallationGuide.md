# Installation Guide

## Student Information System

### 1. Project Requirements

To run this project, you need:

- Java Development Kit (JDK 25 or a compatible version).
- Eclipse IDE for Java Developers.
- A Windows, Linux, or macOS computer.

### 2. Install Java

1. Download and install the JDK.
2. Open Command Prompt or Terminal.
3. Type `java -version`.
4. Press Enter.
5. Verify that Java is installed successfully.

### 3. Install Eclipse

1. Download and install Eclipse IDE for Java Developers.
2. Open Eclipse.
3. Select a workspace folder.
4. Click Launch.

### 4. Open the Project

1. Open Eclipse.
2. Select File → Open Projects from File System.
3. Browse to the StudentInformationSystem project folder.
4. Select the project.
5. Click Finish.
6. Expand the project in Package Explorer.

### 5. Run the Application

1. Expand the `src` folder.
2. Open `StudentInformationSystem.java`.
3. Right-click inside the editor.
4. Select Run As → Java Application.
5. The application menu will appear in the Console.

### 6. Using the Application

Choose a menu number and follow the instructions displayed in the Console.

Available operations:

1. Add New Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit

### 7. Data Storage

The application uses an `ArrayList<Student>` to manage student records during program execution.

Student information is stored temporarily in memory.

- Records can be added, viewed, searched, updated, and deleted while the application is running.
- Records are not saved permanently.
- All records are cleared when the application is closed.

### 8. Troubleshooting

- If Java is not recognized, verify that the JDK is installed and configured correctly.
- If Eclipse does not run the project, check that the project uses a compatible JDK.
- If the main class does not run, verify that `StudentInformationSystem.java` contains the `main()` method.
- If compilation errors appear, check the Java source files for errors.

### 9. Conclusion

Follow these instructions to install, open, and run the Student Information System successfully using Java and Eclipse IDE.