/**
 * CustomException.java
 * Demonstrates creating and throwing a user-defined checked exception.
 */
class InsufficientAttendanceException extends Exception {
    public InsufficientAttendanceException(String message) {
        super(message);
    }
}

public class CustomException {
    public static void verifyExamEligibility(String studentName, double attendancePercent)
            throws InsufficientAttendanceException {
        final double REQUIRED_ATTENDANCE = 75.0;
        if (attendancePercent < REQUIRED_ATTENDANCE) {
            throw new InsufficientAttendanceException(
                studentName + " has " + attendancePercent + "% attendance (minimum " + REQUIRED_ATTENDANCE + "% required)."
            );
        }
        System.out.println(studentName + " is eligible for final exams (" + attendancePercent + "%).");
    }

    public static void main(String[] args) {
        try {
            verifyExamEligibility("Arjun", 86.5);
            verifyExamEligibility("Karan", 68.0);
        } catch (InsufficientAttendanceException e) {
            System.out.println("Eligibility Check Failed: " + e.getMessage());
        }
    }
}
