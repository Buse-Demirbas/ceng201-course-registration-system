/*
Name: Buse DEMİRBAŞ
Student ID: 240444050
TOPIC: 1
 */

package university;

//This class stores students in a singly linked list.
// Singly linked list managing registered students from the first node (head).
public class StudentList {
    private StudentNode head;

// Creates an empty student list.
    public StudentList() {
        this.head = null;
    }

// Adds a new student to the end of the list.
    public void addStudent(Student s) {
        StudentNode newNode = new StudentNode(s);
        if (head == null) { // empty list case
            head = newNode;
            return;
        }
// Finds the last node in the list.
        StudentNode current = head;
        while (current.next != null) { // walk to the tail
            current = current.next;
        }
        current.next = newNode;  // Connect the last node to the new node.
    }

// Removes a student using their ID.
    public boolean removeStudent(int id) {
        if (head == null) {
            return false;
        }
        if (head.data.getStudentId() == id) {
            head = head.next;
            return true;
        }

// Search for the node before the student we want to remove.
        StudentNode current = head;
        while (current.next != null && current.next.data.getStudentId() != id) {
            current = current.next;
        }
        if (current.next == null) {
            return false;
        }

// Skip the node that needs to be removed.
        current.next = current.next.next;
        return true;
    }

// Searches for a student with the given ID.
    public Student findStudent(int id) {
        StudentNode current = head;
// Check each node until the student is found or the list ends.
        while (current != null) {
            if (current.data.getStudentId() == id) {
                return current.data;
            }
            current = current.next;
        }
        return null; // (if there is no matching student)
    }

// Prints all students.
    public void printList() {
        if (head == null) {
            System.out.println("Student list is empty.");
            return;
        }

// Start from the head and print each student.
        StudentNode current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    // Converts the linked list into an array without modifying the original nodes.
    public Student[] toArray() {
        int count = 0;
        StudentNode current = head;
        while (current != null) {
            count++;
            current = current.next;
        }

        Student[] result = new Student[count];
        current = head;
        int index = 0;
        while (current != null) {
            result[index++] = current.data;
            current = current.next;
        }
        return result;
    }
}
