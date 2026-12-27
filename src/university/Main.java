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

        System.out.println("\n=== TASK 2: REGISTRATION QUEUE TEST SCENARIO ===");

// Create the FIFO queue for pending course registration requests
        RegistrationQueue queue = new RegistrationQueue();

// Enqueue 8 requests with student IDs, course codes, and timestamps
        queue.enqueue(new RegistrationRequest(250444039, "CENG201", 1735250001L));
        queue.enqueue(new RegistrationRequest(240446021, "SENG211", 1735250002L));
        queue.enqueue(new RegistrationRequest(240444049, "EEE205",  1735250003L));
        queue.enqueue(new RegistrationRequest(240446017, "MAT201",  1735250004L));
        queue.enqueue(new RegistrationRequest(240331015, "MAT221",  1735250005L));
        queue.enqueue(new RegistrationRequest(240444050, "CENG201", 1735250006L));
        queue.enqueue(new RegistrationRequest(210445011, "SENG211", 1735250007L));
        queue.enqueue(new RegistrationRequest(230444404, "EEE205",  1735250008L));

// Show all queued requests before dequeuing
        System.out.println("\n--- Initial Queue After Adding 8 Requests ---");
        queue.printQueue();

// Process the first 3 requests in FIFO order
        System.out.println("\n--- Processing (Dequeuing) 3 Requests ---");
        System.out.println("Dequeued 1: " + queue.dequeue());
        System.out.println("Dequeued 2: " + queue.dequeue());
        System.out.println("Dequeued 3: " + queue.dequeue());

        System.out.println("\n--- Remaining Queue ---");
        System.out.println("Remaining size: " + queue.size());
        queue.printQueue();

        System.out.println("\n=== TASK 3: DROP STACK TEST SCENARIO ===");

// Create the LIFO stack for dropped course records
        DropStack dropStack = new DropStack();

// Push 5 drop records onto the stack
        dropStack.push(new DropRecord(250444039, "CENG201", 1735250101L));
        dropStack.push(new DropRecord(240446021, "SENG211", 1735250102L));
        dropStack.push(new DropRecord(240444049, "EEE205",  1735250103L));
        dropStack.push(new DropRecord(240446017, "MAT201",  1735250104L));
        dropStack.push(new DropRecord(240444050, "CENG201", 1735250105L));

// Inspect the top record without removing it
        System.out.println("\n--- Top Record (peek) ---");
        System.out.println("Peek: " + dropStack.peek());

// Pop 2 records in LIFO order
        System.out.println("\n--- Popping 2 Records (LIFO) ---");
        System.out.println("Popped 1: " + dropStack.pop());
        System.out.println("Popped 2: " + dropStack.pop());

// Print the remaining records in the stack
        System.out.println("\n--- Remaining Drop Stack ---");
        dropStack.printStack();


        System.out.println("\n=== TASK 4: UNIVERSITY SYSTEM INTEGRATION TEST ===");

        UniversitySystem system = new UniversitySystem();

        // Add 10 students to the system.
        system.addStudent(new Student(240444050, "Buse Demirbaş", "Computer Engineering", 3.10, 48));
        system.addStudent(new Student(240444039, "Zeynep Ece Özaslan", "Computer Engineering", 3.45, 45));
        system.addStudent(new Student(240446021, "Arda Öztekin", "Software Engineering", 4.00, 60));
        system.addStudent(new Student(240444049, "Ferzan Özkan", "Computer Engineering", 3.72, 52));
        system.addStudent(new Student(240446017, "Mehmet Uryan", "Software Engineering", 2.85, 38));
        system.addStudent(new Student(240331015, "Dila Terzi", "Aviation Management", 3.90, 56));
        system.addStudent(new Student(210445011, "Özlem Uyar", "Computer Engineering", 2.65, 35));
        system.addStudent(new Student(230444404, "Anıl Öztürk", "Software Engineering", 3.25, 42));
        system.addStudent(new Student(240444055, "Verda Göçer", "Computer Engineering", 3.60, 50));
        system.addStudent(new Student(240446030, "Esra Usta", "Software Engineering", 2.95, 40));

        // Add 5 registration requests to the queue.
        system.addRegistrationRequest(new RegistrationRequest(240444050, "CENG201", 1735250201L));
        system.addRegistrationRequest(new RegistrationRequest(240446021, "SENG211", 1735250202L));
        system.addRegistrationRequest(new RegistrationRequest(240444049, "EEE205", 1735250203L));
        system.addRegistrationRequest(new RegistrationRequest(240446017, "MAT201", 1735250204L));
        system.addRegistrationRequest(new RegistrationRequest(240331015, "MAT221", 1735250205L));

        // Add 2 course drop records to the stack.
        system.addDropRecord(new DropRecord(240446021, "SENG211", 1735250301L));
        system.addDropRecord(new DropRecord(240444050, "CENG201", 1735250302L));

        // Process 4 registration requests from the queue.
        System.out.println("\n--- Processing 4 Registration Requests ---");

        for (int i = 1; i <= 4; i++) {
            RegistrationRequest processed = system.processRegistrationRequest();
            System.out.println("Processed request " + i + ": " + processed);
        }

        // Print the current state of the system.
        system.printSystemSummary();

    }
}
