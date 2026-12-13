
import java.io.*;
import java.util.*;

public class StudentFileHandler {

    private static final String FILE_NAME = "students.txt";

    // Save student records
    public static void saveStudents(StudentLinkedList list) {

        try (PrintWriter writer = new PrintWriter(
                new FileWriter(FILE_NAME))) {

            Node temp = list.head;

            while (temp != null) {

                Student s = temp.data;

                writer.println(
                    s.rollNo + "," +
                    s.name + "," +
                    s.course + "," +
                    s.marks
                );

                temp = temp.next;
            }

            System.out.println("Students saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
        }
    }

    // Load student records
    public static void loadStudents(StudentLinkedList list) {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No previous student records found.");
            return;
        }

        try (Scanner sc = new Scanner(file)) {

            while (sc.hasNextLine()) {

                String line = sc.nextLine();
                String[] data = line.split(",", 4);

                if (data.length == 4) {

                    int rollNo = Integer.parseInt(data[0]);
                    String name = data[1];
                    String course = data[2];
                    double marks = Double.parseDouble(data[3]);

                    Student student = new Student(
                        rollNo, name, course, marks
                    );

                    list.addStudent(student);
                }
            }

            System.out.println("Student records loaded successfully!");

        } catch (Exception e) {
            System.out.println("Error loading records: " + e.getMessage());
        }
    }
}
