/**
 * VariablesAndDataTypes.java
 * Demonstrates Java primitive data types, reference types, and constants.
 */
public class VariablesAndDataTypes {
    public static void main(String[] args) {
        // Integer types
        byte semester = 6;
        short year = 2026;
        int rollNumber = 1042;
        long totalSubmissions = 1_500_000L;

        // Floating-point types
        float attendancePercent = 92.5f;
        double cgpa = 8.74;

        // Character and boolean
        char grade = 'A';
        boolean isEligibleForPlacements = true;

        // Reference type and constant
        String branch = "Computer Science";
        final double MIN_CGPA_CUTOFF = 7.0;

        System.out.println("=== Student Academic Profile ===");
        System.out.println("Branch          : " + branch);
        System.out.println("Roll Number     : " + rollNumber);
        System.out.println("Semester / Year : " + semester + " / " + year);
        System.out.println("Attendance      : " + attendancePercent + "%");
        System.out.println("CGPA            : " + cgpa + " (Cutoff: " + MIN_CGPA_CUTOFF + ")");
        System.out.println("Grade           : " + grade);
        System.out.println("Eligible        : " + isEligibleForPlacements);
        System.out.println("Total Platform Submissions: " + totalSubmissions);
    }
}
