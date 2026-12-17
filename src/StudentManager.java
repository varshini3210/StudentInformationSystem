
import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    // Add a new student
    public void addStudent(Student student) {

        if (searchStudent(student.getStudentId()) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        students.add(student);
        System.out.println("Student added successfully!");
    }

    // View all students
    public void viewAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        System.out.printf("%-15s %-20s %-8s %-10s %-20s%n",
                "Student ID", "Name", "Age", "Grade", "Contact");

        System.out.println("--------------------------------------------------------------------------");

        for (Student student : students) {
            System.out.printf("%-15s %-20s %-8d %-10.2f %-20s%n",
                    student.getStudentId(),
                    student.getName(),
                    student.getAge(),
                    student.getGrade(),
                    student.getContact());
        }
    }

    // Search student by ID or name
    public Student searchStudent(String value) {

        for (Student student : students) {

            if (student.getStudentId().equalsIgnoreCase(value)
                    || student.getName().equalsIgnoreCase(value)) {
                return student;
            }
        }

        return null;
    }

    // Update student details
    public void updateStudent(String studentId, String name,
                              int age, double grade, String contact) {

        Student student = searchStudent(studentId);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        student.setName(name);
        student.setAge(age);
        student.setGrade(grade);
        student.setContact(contact);

        System.out.println("Student updated successfully!");
    }

    // Delete student by ID
    public void deleteStudent(String studentId) {

        Student student = searchStudent(studentId);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        students.remove(student);
        System.out.println("Student deleted successfully!");
    }
}
