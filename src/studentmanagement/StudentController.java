package studentmanagement;
public class StudentController {
    private StudentModel model;
    private StudentView view;

    public StudentController(StudentModel model, StudentView view) {
        this.model = model;
        this.view = view;
    }

    public void start() {
        boolean running = true;
        while (running) {
            view.printMenu();
            int choice = view.getIntInput();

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
                    running = false;
                    view.displayMessage("Exiting... Goodbye!");
                    break;
                default:
                    view.displayMessage("Invalid choice. Try again.");
            }
        }
    }

    private void addStudent() {
        int id = getIdFromUser();
        if (model.getStudentById(id) != null) {
            view.displayMessage("Student with this ID already exists!");
            return;
        }
        String name = view.getStringInput("Enter name: ");
        int age = getIntFromUser("Enter age: ");
        String dept = view.getStringInput("Enter department: ");

        model.addStudent(new Student(id, name, age, dept));
        view.displayMessage("Student added successfully.");
    }

    private void viewAllStudents() {
        view.displayStudentList(model.getAllStudents());
    }

    private void searchStudent() {
        int id = getIdFromUser();
        Student s = model.getStudentById(id);
        view.displayStudent(s);
    }

    private void updateStudent() {
        int id = getIdFromUser();
        Student s = model.getStudentById(id);
        if (s == null) {
            view.displayMessage("Student not found.");
            return;
        }
        String name = view.getStringInput("Enter new name: ");
        int age = getIntFromUser("Enter new age: ");
        String dept = view.getStringInput("Enter new department: ");

        if (model.updateStudent(id, name, age, dept)) {
            view.displayMessage("Student updated successfully.");
        } else {
            view.displayMessage("Update failed.");
        }
    }

    private void deleteStudent() {
        int id = getIdFromUser();
        if (model.deleteStudent(id)) {
            view.displayMessage("Student deleted successfully.");
        } else {
            view.displayMessage("Student not found.");
        }
    }

    private int getIdFromUser() {
        return getIntFromUser("Enter student ID: ");
    }

    private int getIntFromUser(String prompt) {
        view.displayMessage(prompt);
        return view.getIntInput();
    }
}


