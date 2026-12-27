/*
 * Name: Buse DEMİRBAŞ
 * Student ID: 240444050
 * TOPIC: 1
 * TASK: 2
 */

package university;

// Queue class to store registration requests.
public class RegistrationQueue {
    private RequestNode front;
    private RequestNode rear;
    private int size;

// Creates an empty queue.
    public RegistrationQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

// Adds a new request to the end of the queue.
    public void enqueue(RegistrationRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("RegistrationRequest cannot be null.");
        }
        RequestNode newNode = new RequestNode(request);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

// Removes the first request from the queue and returns it.
    public RegistrationRequest dequeue() {
        if (front == null) {
            return null;
        }
        RegistrationRequest removed = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return removed;
    }

// Returns the number of requests currently waiting in the queue.
    public int size() {
        return size;
    }

// Checks whether the queue has any pending requests.
    public boolean isEmpty() {
        return front == null;
    }

// Prints all requests in the queue.
    public void printQueue() {
        if (front == null) {
            System.out.println("Queue is empty.");
            return;
        }
        RequestNode current = front;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
