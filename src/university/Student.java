/*
Name: Buse DEMİRBAŞ
Student ID: 240444050
TOPIC: 1
 */

package university;

// Instance Variables (Fields)

public class Student { // Represents a single student record with basic academic information.
    private int studentId; // Unique numeric ID used to identify the student.
    private String name; // It represents the student's full name.
    private String department; // For the department the student belongs to.
    private double gpa; // Current GPA value
    private int completedCredits; // Total number of academic credits completed by the student.

// Constructor
    public Student(int studentId, String name, String department, double gpa, int completedCredits) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
        this.completedCredits = completedCredits;
    }

// Getter and Setter Methods
// Getter Method: Reads private student fields safely outside the class.
// Setter Method: Updates student details when academic records change.
    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public int getCompletedCredits() {
        return completedCredits;
    }

    public void setCompletedCredits(int completedCredits) {
        this.completedCredits = completedCredits;
    }

// Formats the student fields into a readable single-line string for printing.
    @Override
    public String toString() {
        return "Student{id=" + studentId +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", gpa=" + gpa +
                ", completedCredits=" + completedCredits + '}';
    }
}
