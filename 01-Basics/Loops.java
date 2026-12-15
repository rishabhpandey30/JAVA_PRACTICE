/**
 * Loops.java
 * Demonstrates for, while, do-while, enhanced for-each loops, break, and continue.
 */
public class Loops {
    public static void main(String[] args) {
        // 1. for loop: sum of first 10 natural numbers
        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            sum += i;
        }
        System.out.println("Sum of 1..10: " + sum);

        // 2. while loop: count digits and reverse a number
        int number = 4829;
        int temp = number;
        int reversed = 0;
        while (temp > 0) {
            int digit = temp % 10;
            reversed = reversed * 10 + digit;
            temp /= 10;
        }
        System.out.println("Original: " + number + " | Reversed: " + reversed);

        // 3. do-while loop: runs at least once
        int countdown = 3;
        System.out.print("Countdown: ");
        do {
            System.out.print(countdown + " ");
            countdown--;
        } while (countdown > 0);
        System.out.println();

        // 4. break and continue: print odd numbers up to 10, stop at 7
        System.out.print("Odd numbers before 7: ");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                continue; // skip even numbers
            }
            if (i == 7) {
                break; // stop loop at 7
            }
            System.out.print(i + " ");
        }
        System.out.println();

        // 5. Nested loop: right-angled star pattern
        System.out.println("Pattern:");
        for (int row = 1; row <= 4; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
