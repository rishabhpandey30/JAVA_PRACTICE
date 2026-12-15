/**
 * TypeCasting.java
 * Demonstrates implicit (widening) casting, explicit (narrowing) casting,
 * and String-to-number conversions commonly used in coding problems.
 */
public class TypeCasting {
    public static void main(String[] args) {
        // 1. Widening casting (automatic): byte -> short -> int -> long -> float -> double
        int solvedCount = 45;
        double solvedAsDouble = solvedCount;
        System.out.println("Widening (int to double): " + solvedAsDouble);

        // 2. Narrowing casting (manual): double -> int (truncates fractional part)
        double averageScore = 88.95;
        int truncatedScore = (int) averageScore;
        System.out.println("Narrowing (double to int): " + truncatedScore);

        // 3. Integer division vs floating-point division
        int totalCorrect = 7;
        int totalQuestions = 10;
        double accuracy = (double) totalCorrect / totalQuestions * 100;
        System.out.println("Accuracy: " + accuracy + "%");

        // 4. Character to ASCII value and back
        char letter = 'A';
        int asciiValue = letter;
        char nextLetter = (char) (letter + 2);
        System.out.println("ASCII of '" + letter + "' is " + asciiValue + ", +2 is '" + nextLetter + "'");

        // 5. String conversions
        String numericText = "2026";
        int parsedYear = Integer.parseInt(numericText);
        String backToString = String.valueOf(parsedYear + 1);
        System.out.println("Parsed int + 1 as String: " + backToString);
    }
}
