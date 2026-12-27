/*
 * Name: Buse DEMİRBAŞ
 * Student ID: 240444050
 * TOPIC: 1
 * TASK: 3
 */

package university;

// Stack class for storing dropped course records.
public class DropStack {
    private DropNode top;
    private int size;

// Creates an empty stack.
    public DropStack() {
        this.top = null;
        this.size = 0;
    }

    // Adds a new record to the top of the stack.
    public void push(DropRecord record) {
        DropNode newNode = new DropNode(record);
        newNode.next = top;
        top = newNode;
        size++;
    }

// Removes and returns the top record.
    public DropRecord pop() {
        if (isEmpty()) {
            return null;
        }
        DropRecord removed = top.data;
        top = top.next;
        size--;
        return removed;
    }

// Returns the top record without removing it.
    public DropRecord peek() {
        if (isEmpty()) {
            return null;
        }
        return top.data;
    }

// Checks if the stack is empty.
    public boolean isEmpty() {
        return top == null;
    }

// Returns the number of records in the stack.
    public int size() {
        return size;
    }

// Prints all records starting from the top.
    public void printStack() {
        if (isEmpty()) {
            System.out.println("Drop stack is empty.");
            return;
        }
        System.out.println("Remaining size: " + size);
        DropNode current = top;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
