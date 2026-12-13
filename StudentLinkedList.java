
import java.util.Scanner;

public class StudentLinkedList {

    Node head;

    // 1. Add Student
    public void addStudent(Student student) {

        if (student.rollNo <= 0) {
            System.out.println("Roll Number must be positive!");
            return;
        }

        if (student.name == null || student.name.trim().isEmpty()
                || student.course == null || student.course.trim().isEmpty()) {
            System.out.println("Name and Course cannot be empty!");
            return;
        }

        if (student.marks < 0 || student.marks > 100) {
            System.out.println("Marks must be between 0 and 100!");
            return;
        }

        Node temp = head;

        while (temp != null) {
            if (temp.data.rollNo == student.rollNo) {
                System.out.println("Roll Number already exists!");
                return;
            }
            temp = temp.next;
        }

        Node newNode = new Node(student);

        if (head == null) {
            head = newNode;
        } else {
            temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }

        System.out.println("Student added successfully!");
    }

    // 2. Display Students
    public void displayStudents() {

        if (head == null) {
            System.out.println("No students found!");
            return;
        }

        Node temp = head;

        while (temp != null) {
            temp.data.display();
            temp = temp.next;
        }
    }

    // 3. Search by Roll Number
    public void searchStudent(int rollNo) {

        Node temp = head;

        while (temp != null) {
            if (temp.data.rollNo == rollNo) {
                System.out.println("Student Found!");
                temp.data.display();
                return;
            }

            temp = temp.next;
        }

        System.out.println("Student not found!");
    }

    // 4. Delete Student
    public void deleteStudent(int rollNo) {

        if (head == null) {
            System.out.println("List is empty!");
            return;
        }

        if (head.data.rollNo == rollNo) {
            head = head.next;
            System.out.println("Student deleted successfully!");
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            if (temp.next.data.rollNo == rollNo) {
                temp.next = temp.next.next;
                System.out.println("Student deleted successfully!");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Student not found!");
    }

    // 5. Update Student
    public void updateStudent(int rollNo, Scanner sc) {

        Node temp = head;

        while (temp != null) {

            if (temp.data.rollNo == rollNo) {

                System.out.print("Enter New Name: ");
                String name = sc.nextLine();

                System.out.print("Enter New Course: ");
                String course = sc.nextLine();

                if (name.trim().isEmpty() || course.trim().isEmpty()) {
                    System.out.println("Name and Course cannot be empty!");
                    return;
                }

                System.out.print("Enter New Marks: ");
                double marks = sc.nextDouble();

                if (marks < 0 || marks > 100) {
                    System.out.println("Marks must be between 0 and 100!");
                    return;
                }

                temp.data.name = name;
                temp.data.course = course;
                temp.data.marks = marks;

                System.out.println("Student updated successfully!");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Student not found!");
    }

    // 6. Sort Students using Bubble Sort
    public void sortStudentsByMarks() {

        if (head == null || head.next == null) {
            System.out.println("Not enough students to sort!");
            return;
        }

        boolean swapped;

        do {
            swapped = false;
            Node temp = head;

            while (temp.next != null) {

                if (temp.data.marks < temp.next.data.marks) {

                    Student tempStudent = temp.data;
                    temp.data = temp.next.data;
                    temp.next.data = tempStudent;

                    swapped = true;
                }

                temp = temp.next;
            }

        } while (swapped);

        System.out.println("Students sorted by marks!");
    }

    // 7. Search Student by Name
    public void searchStudentByName(String name) {

        Node temp = head;
        boolean found = false;

        while (temp != null) {

            if (temp.data.name.equalsIgnoreCase(name)) {
                System.out.println("Student Found!");
                temp.data.display();
                found = true;
            }

            temp = temp.next;
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }

    // 8. Count Total Students
    public void countStudents() {

        int count = 0;
        Node temp = head;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        System.out.println("Total Registered Students: " + count);
    }
}
