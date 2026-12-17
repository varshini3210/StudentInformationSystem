
import java.util.Scanner;

public class StudentInformationSystem {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentManager manager = new StudentManager();

    public static void main(String[] args) {

        int choice;

        do {
            displayMenu();

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewAllStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println(
                        "Thank you for using Student Information System!");
                    break;

                default:
                    System.out.println(
                        "Invalid choice! Please enter a number from 1 to 6.");
            }

        } while (choice != 6);

        scanner.close();
    }

    private static void displayMenu() {

        System.out.println("\n=== STUDENT INFORMATION SYSTEM ===");
        System.out.println("1. Add New Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
    }

    private static void addStudent() {

        System.out.println("\n=== ADD NEW STUDENT ===");

        String studentId = readText("Enter Student ID: ");
        String name = readText("Enter Name: ");
        int age = readAge("Enter Age: ");
        double grade = readGrade("Enter Grade: ");
        String contact = readText("Enter Contact: ");

        Student student = new Student(
            name, age, grade, studentId, contact);

        manager.addStudent(student);
    }

    private static void viewAllStudents() {

        System.out.println("\n=== ALL STUDENTS ===");
        manager.viewAllStudents();
    }

    private static void searchStudent() {

        System.out.println("\n=== SEARCH STUDENT ===");

        String value = readText("Enter Student ID or Name: ");

        Student student = manager.searchStudent(value);

        if (student == null) {
            System.out.println("Student not found!");
        } else {
            System.out.println("\nFound Student:");
            student.displayInfo();
        }
    }

    private static void updateStudent() {

        System.out.println("\n=== UPDATE STUDENT ===");

        String studentId = readText("Enter Student ID to update: ");

        if (manager.searchStudent(studentId) == null) {
            System.out.println("Student not found!");
            return;
        }

        String name = readText("Enter New Name: ");
        int age = readAge("Enter New Age: ");
        double grade = readGrade("Enter New Grade: ");
        String contact = readText("Enter New Contact: ");

        manager.updateStudent(
            studentId, name, age, grade, contact);
    }

    private static void deleteStudent() {

        System.out.println("\n=== DELETE STUDENT ===");

        String studentId = readText("Enter Student ID to delete: ");

        manager.deleteStudent(studentId);
    }

    private static String readText(String prompt) {

        while (true) {
            System.out.print(prompt);

            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println(
                "Input cannot be empty. Please try again.");
        }
    }

    private static int readInt(String prompt) {

        while (true) {
            System.out.print(prompt);

            String value = scanner.nextLine().trim();

            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input! Please enter a whole number.");
            }
        }
    }

    private static int readAge(String prompt) {

        while (true) {
            int age = readInt(prompt);

            if (ValidationUtils.isValidAge(age)) {
                return age;
            }

            System.out.println("Age must be a positive number!");
        }
    }

    private static double readGrade(String prompt) {

        while (true) {
            System.out.print(prompt);

            String value = scanner.nextLine().trim();

            try {
                double grade = Double.parseDouble(value);

                if (ValidationUtils.isValidGrade(grade)) {
                    return grade;
                }

                System.out.println(
                    "Grade must be between 0 and 100!");

            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input! Please enter a valid number.");
            }
        }
    }
}
