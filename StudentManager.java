import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student Added Successfully!");
    }

    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No Students Found.");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }

    public void searchStudent(int rollNo) {

        for (Student s : students) {

            if (s.getRollNo() == rollNo) {
                System.out.println(s);
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    public void deleteStudent(int rollNo) {

        for (Student s : students) {

            if (s.getRollNo() == rollNo) {
                students.remove(s);
                System.out.println("Student Deleted.");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }
}
