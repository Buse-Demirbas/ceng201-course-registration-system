/*
 * Name: Buse DEMİRBAŞ
 * Student ID: 240444050
 * TOPIC: 1
 * TASK: 3
 */

package university;

// Node class used to store dropped course records in a linked list.
public class DropNode {
    DropRecord data;
    DropNode next;

// Creates a new node with the given drop record.
    public DropNode(DropRecord data) {
        this.data = data;
        this.next = null; // There is no next node when it is first created.
    }
}
