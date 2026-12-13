
import java.util.Scanner;

public class StudentManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentLinkedList list = new StudentLinkedList();

        // Load saved records
        StudentFileHandler.loadStudents(list);

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student by Roll No");
            System.out.println("4. Delete Student");
            System.out.println("5. Update Student");
            System.out.println("6. Sort Students by Marks");
            System.out.println("7. Search Student by Name");
            System.out.println("8. Count Total Students");
            System.out.println("9. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Roll No: ");
                    int roll = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    Student s = new Student(roll, name, course, marks);
                    list.addStudent(s);
                    StudentFileHandler.saveStudents(list);
                    break;

                case 2:
                    list.displayStudents();
                    break;

                case 3:
                    System.out.print("Enter Roll No: ");
                    int searchRoll = sc.nextInt();
                    list.searchStudent(searchRoll);
                    break;

                case 4:
                    System.out.print("Enter Roll No to Delete: ");
                    int deleteRoll = sc.nextInt();
                    list.deleteStudent(deleteRoll);
                    StudentFileHandler.saveStudents(list);
                    break;

                case 5:
                    System.out.print("Enter Roll No to Update: ");
                    int updateRoll = sc.nextInt();
                    sc.nextLine();

                    list.updateStudent(updateRoll, sc);
                    StudentFileHandler.saveStudents(list);
                    break;

                case 6:
                    list.sortStudentsByMarks();
                    list.displayStudents();
                    StudentFileHandler.saveStudents(list);
                    break;

                case 7:
                    sc.nextLine();
                    System.out.print("Enter Student Name: ");
                    String searchName = sc.nextLine();

                    list.searchStudentByName(searchName);
                    break;

                case 8:
                    list.countStudents();
                    break;

                case 9:
                    StudentFileHandler.saveStudents(list);
                    System.out.println("Thank you for using the system!");
                    System.out.println("Exiting Student Management System...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 9);

        sc.close();
    }
}
