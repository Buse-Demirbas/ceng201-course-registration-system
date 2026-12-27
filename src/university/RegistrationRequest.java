/*
 * Name: Buse DEMİRBAŞ
 * Student ID: 240444050
 * TOPIC: 1
 * TASK: 2
 */

package university;

// Stores the information about a student's course registration request.
public class RegistrationRequest {
    private final int studentId;
    private final String courseCode;
    private final long requestTime;

// Initializes the request information.
    public RegistrationRequest(int studentId, String courseCode, long requestTime) {
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.requestTime = requestTime;
    }

    public int getStudentId() {
        return studentId; // Returns the student's ID.
    }

    public String getCourseCode() {
        return courseCode; // Returns the course code.
    }

    public long getRequestTime() {
        return requestTime; // Returns when the request was submitted.
    }

// Converts the request information into a string.
    @Override
    public String toString() {
        return "RegistrationRequest{studentId=" + studentId
                + ", courseCode='" + courseCode + '\''
                + ", requestTime=" + requestTime + '}';
    }
}
