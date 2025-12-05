import java.io.*;
import java.util.*;

public class StudentManagement {
    private List<Student> students = new ArrayList<>();
    private final String FILE_NAME = "students.txt";

    public StudentManagement() {
        loadFromFile();
    }

    public void addStudent(Student student) {
        students.add(student);
        saveToFile();
        System.out.println("Student added successfully!");
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No records found.");
            return;
        }

        System.out.println("\n--- Student List ---");
        for (Student s : students) {
            System.out.println("ID: " + s.getId() +
                    " | Name: " + s.getName() +
                    " | Course: " + s.getCourse() +
                    " | Age: " + s.getAge());
        }
    }

    public Student searchStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    public void updateStudent(int id, String name, String course, int age) {
        Student s = searchStudent(id);
        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        s.setName(name);
        s.setCourse(course);
        s.setAge(age);
        saveToFile();
        System.out.println("Student updated successfully!");
    }

    public void deleteStudent(int id) {
        Student s = searchStudent(id);
        if (s == null) {
            System.out.println("Not found!");
            return;
        }

        students.remove(s);
        saveToFile();
        System.out.println("Student deleted successfully!");
    }

    private void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                pw.println(s);
            }
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    private void loadFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                students.add(new Student(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        Integer.parseInt(data[3])
                ));
            }
        } catch (IOException ignored) {}
    }
}
