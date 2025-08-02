package studentmanagement;
import java.util.ArrayList;
import java.util.List;

public class StudentModel {
    private List<Student> students;

    public StudentModel() {
        students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student getStudentById(int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    public boolean updateStudent(int id, String name, int age, String department) {
        Student s = getStudentById(id);
        if (s != null) {
            s.setName(name);
            s.setAge(age);
            s.setDepartment(department);
            return true;
        }
        return false;
    }

    public boolean deleteStudent(int id) {
        Student s = getStudentById(id);
        if (s != null) {
            students.remove(s);
            return true;
        }
        return false;
    }
}
