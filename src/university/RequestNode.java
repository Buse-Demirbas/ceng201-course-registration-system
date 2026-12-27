/*
 * Name: Buse DEMİRBAŞ
 * Student ID: 240444050
 * TOPIC: 1
 * TASK: 2
 */

package university;

// Singly linked list node for queued course registration requests.
public class RequestNode {
    RegistrationRequest data;
    RequestNode next;

// Creates a node with the given registration request.
    public RequestNode(RegistrationRequest data) {
        this.data = data;
        this.next = null; // The next node is empty at the beginning.
    }
}
