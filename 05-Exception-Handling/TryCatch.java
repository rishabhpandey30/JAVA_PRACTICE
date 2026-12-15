/**
 * TryCatch.java
 * Demonstrates handling ArithmeticException, ArrayIndexOutOfBoundsException,
 * NumberFormatException, and using the finally block.
 */
public class TryCatch {
    public static int safeDivide(int numerator, int denominator) {
        try {
            return numerator / denominator;
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero (" + e.getMessage() + ")");
            return 0;
        } finally {
            System.out.println("Division attempt finished.");
        }
    }

    public static void main(String[] args) {
        System.out.println("10 / 2 = " + safeDivide(10, 2));
        System.out.println("10 / 0 = " + safeDivide(10, 0));

        String[] rawInputs = {"42", "abc", "99"};
        for (int i = 0; i <= rawInputs.length; i++) {
            try {
                int parsed = Integer.parseInt(rawInputs[i]);
                System.out.println("Parsed value at index " + i + ": " + parsed);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number at index " + i + ": '" + rawInputs[i] + "'");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Index " + i + " is out of bounds for array length " + rawInputs.length);
            }
        }
    }
}
