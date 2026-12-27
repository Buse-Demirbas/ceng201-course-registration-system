/*
 * Name: Buse DEMİRBAŞ
 * Student ID: 240444050
 * TOPIC: 1
 * TASK: 3
 */

package university;

// Stores information about a student's dropped course.
public class DropRecord {
    private int studentId;
    private String courseCode;
    private long timestamp;

// Sets the information for the drop record.
    public DropRecord(int studentId, String courseCode, long timestamp) {
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.timestamp = timestamp;
    }

    public int getStudentId() {
        return studentId; // Returns the student ID.
    }

    public String getCourseCode() {
        return courseCode; // Returns the course code.
    }

    public long getTimestamp() {
        return timestamp;  // Returns the time when the course was dropped.
    }

// Displays the drop record as a string.
    @Override
    public String toString() {
        return "DropRecord{" +
                "studentId=" + studentId +
                ", courseCode='" + courseCode + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}
