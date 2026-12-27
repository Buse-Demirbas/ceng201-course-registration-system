/*
 * Name: Buse DEMİRBAŞ
 * Student ID: 240444050
 * TOPIC: 1
 * MAIN TEST
 */

package university;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TASK 1: STUDENT LIST TEST SCENARIO ===");

// Create the linked list for registered students
        StudentList studentList = new StudentList();

// Insert 5 sample students into the list
        studentList.addStudent(new Student(39, "Zeynep Ece Özaslan", "Computer Engineering", 3.45, 45));
        studentList.addStudent(new Student(21, "Mehmet Uryan", "Software Engineering", 2.85, 38));
        studentList.addStudent(new Student(49, "Ferzan Özkan", "Computer Engineering", 3.72, 52));
        studentList.addStudent(new Student(17, "Arda Öztekin", "Software Engineering", 4.00, 60));
        studentList.addStudent(new Student(15, "Dila Terzi", "Aviation Management", 3.90, 56));

// Print the list right after initial insertions
        System.out.println("\n--- Initial List After Adding 5 Students ---");
        studentList.printList();

// Remove one student by ID and check the result
        System.out.println("\n--- Removing Student with ID 15 ---");
        boolean removed = studentList.removeStudent(15);
        System.out.println("Removed ID 15: " + removed);

// Search for an existing student ID
        System.out.println("\n--- Finding Student with ID 17 ---");
        Student found = studentList.findStudent(17);
        System.out.println("Search Result (ID 17): " + (found != null ? found : "Not found"));

// Print the final state of the student list
        System.out.println("\n--- Final Student List ---");
        studentList.printList();
    }
}
