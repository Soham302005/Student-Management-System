
public class Student {
    int rollNo;
    String name;
    String course;
    double marks;

    public Student(int rollNo, String name, String course, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    public String getGrade() {

    if (marks >= 90) {
        return "A+";
    } 
    else if (marks >= 80) {
        return "A";
    } 
    else if (marks >= 70) {
        return "B";
    } 
    else if (marks >= 60) {
        return "C";
    } 
    else if (marks >= 40) {
        return "D";
    } 
    else {
        return "Fail";
    }
}
   public void display() {
    System.out.println("Roll No: " + rollNo);
    System.out.println("Name: " + name);
    System.out.println("Course: " + course);
    System.out.println("Marks: " + marks);
    System.out.println("Grade: " + getGrade());
    System.out.println("----------------------");
}
}
