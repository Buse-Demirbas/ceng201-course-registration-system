/*
Name: Buse DEMİRBAŞ
Student ID: 240444050
TOPIC: 1
 */

package university;

public class StudentNode { // Represents a single node in the singly linked student list.
    Student data; // Student object stored in this node.
    StudentNode next; // Pointer to the next node in the chain.

// Constructor
    public StudentNode(Student data) {
// Initializes the node with student data and no next link yet.
        this.data = data;
        this.next = null;
    }
}
