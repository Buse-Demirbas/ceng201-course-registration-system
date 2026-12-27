/*
- Name: Buse DEMİRBAŞ
- Student ID: 240444050
- TOPIC: 1
- TASK: 4
 */

package university;

// Coordinates StudentList, RegistrationQueue, DropStack, and GPA-based sorting.
public class UniversitySystem {
    private final StudentList studentList;
    private final RegistrationQueue registrationQueue;
    private final DropStack dropStack;

    // Initializes the three data structures used by the system.
    public UniversitySystem() {
        this.studentList = new StudentList();
        this.registrationQueue = new RegistrationQueue();
        this.dropStack = new DropStack();
    }

    // Adds a student to the registered students list.
    public void addStudent(Student student) {
        if (student == null) {
            return;
        }
        studentList.addStudent(student);
    }

    // Another method for adding a student.
    public void registerStudent(Student student) {
        addStudent(student);
    }

    // Adds a registration request to the queue.
    public void addRegistrationRequest(RegistrationRequest request) {
        if (request == null) {
            return;
        }
        registrationQueue.enqueue(request);
    }

    // Another method for submitting a registration request.
    public void submitRegistrationRequest(RegistrationRequest request) {
        addRegistrationRequest(request);
    }

    // Adds a course drop record to the stack.
    public void addDropRecord(DropRecord record) {
        if (record == null) {
            return;
        }
        dropStack.push(record);
    }

    // Creates and adds a new drop record.
    public void dropCourse(int studentId, String courseCode, long timestamp) {
        addDropRecord(new DropRecord(studentId, courseCode, timestamp));
    }

    // Processes the next registration request in the queue.
    public RegistrationRequest processRegistrationRequest() {
        RegistrationRequest request = registrationQueue.dequeue();

        if (request == null) {
            System.out.println("No pending registration requests.");
            return null;
        }

        return request;
    }

    // Processes a request and adds the student if they are not already registered.
    public RegistrationRequest processNextRegistration(Student studentIfNew) {
        RegistrationRequest request = processRegistrationRequest();

        if (request == null) {
            return null;
        }

        Student existing = studentList.findStudent(request.getStudentId());

        if (existing == null && studentIfNew != null
                && studentIfNew.getStudentId() == request.getStudentId()) {
            studentList.addStudent(studentIfNew);
        }

        return request;
    }

    // Removes and returns the last drop record.
    public DropRecord undoLastDrop() {
        return dropStack.pop();
    }

    // Shows the last drop record without removing it.
    public DropRecord peekLastDrop() {
        return dropStack.peek();
    }

    // Searches for a student using their ID.
    public Student findStudent(int studentId) {
        return studentList.findStudent(studentId);
    }

    // Removes a student from the list.
    public boolean removeStudent(int studentId) {
        return studentList.removeStudent(studentId);
    }

    // Gets all students from the linked list.
    private Student[] collectStudentsSnapshot() {
        return studentList.toArray();
    }

    // Sorts a copy of the students by GPA from highest to lowest.
    public Student[] sortStudentsByGpa(Student[] students) {
        if (students == null) {
            return new Student[0];
        }

        Student[] sorted = new Student[students.length];

        // Copies the original array so its order does not change.
        for (int i = 0; i < students.length; i++) {
            sorted[i] = students[i];
        }

        // Insertion Sort
        for (int i = 1; i < sorted.length; i++) {
            Student key = sorted[i];
            int j = i - 1;

            while (j >= 0 && sorted[j].getGpa() < key.getGpa()) {
                sorted[j + 1] = sorted[j];
                j--;
            }

            sorted[j + 1] = key;
        }

        return sorted;
    }

    // Prints all registered students.
    public void printStudentList() {
        System.out.println("\n--- Registered Students (Linked List) ---");
        studentList.printList();
    }

    // Prints all pending registration requests.
    public void printRegistrationQueue() {
        System.out.println("\n--- Pending Registration Queue ---");
        registrationQueue.printQueue();
    }

    // Prints all course drop records.
    public void printDropStack() {
        System.out.println("\n--- Drop History Stack ---");
        dropStack.printStack();
    }

    // Prints students sorted by GPA.
    public void printStudentsSortedByGpa() {
        Student[] students = collectStudentsSnapshot();
        printStudentsSortedByGpa(students);
    }

    // Sorts and prints the given student array.
    public void printStudentsSortedByGpa(Student[] students) {
        System.out.println("\n--- Students Sorted by GPA (Insertion Sort, Descending) ---");

        Student[] sorted = sortStudentsByGpa(students);

        if (sorted.length == 0) {
            System.out.println("No students to display.");
            return;
        }

        for (Student student : sorted) {
            System.out.println(student);
        }
    }

    // Prints the current state of all parts of the system.
    public void printSystemSummary() {
        printStudentList();
        printRegistrationQueue();
        printDropStack();
        printStudentsSortedByGpa();
    }
}