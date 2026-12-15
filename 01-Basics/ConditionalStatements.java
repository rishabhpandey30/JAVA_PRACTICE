/**
 * ConditionalStatements.java
 * Demonstrates if-else-if ladders, nested conditions, ternary operator, and switch.
 */
public class ConditionalStatements {
    public static void main(String[] args) {
        int score = 84;
        int codingProblemsSolved = 120;

        // 1. if-else-if ladder for grading
        String performance;
        if (score >= 90) {
            performance = "Outstanding";
        } else if (score >= 75) {
            performance = "Very Good";
        } else if (score >= 60) {
            performance = "Average";
        } else {
            performance = "Needs Improvement";
        }
        System.out.println("Score: " + score + " -> " + performance);

        // 2. Logical operators and ternary operator
        boolean shortlisted = (score >= 75 && codingProblemsSolved >= 100);
        String status = shortlisted ? "Shortlisted for Technical Round" : "Keep Practicing";
        System.out.println("Interview Status: " + status);

        // 3. Switch statement for interview round lookup
        int roundNumber = 2;
        switch (roundNumber) {
            case 1:
                System.out.println("Round 1: Online Coding Assessment");
                break;
            case 2:
                System.out.println("Round 2: Data Structures & Algorithms Interview");
                break;
            case 3:
                System.out.println("Round 3: Core CS & System Design");
                break;
            case 4:
                System.out.println("Round 4: HR & Behavioral");
                break;
            default:
                System.out.println("Invalid round number.");
        }
    }
}
