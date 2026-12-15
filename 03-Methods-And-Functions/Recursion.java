/**
 * Recursion.java
 * Demonstrates classic easy-to-medium recursive problems:
 * factorial, Fibonacci, sum of digits, and binary search.
 */
public class Recursion {
    public static long factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static int sumOfDigits(int n) {
        if (n == 0) {
            return 0;
        }
        return (n % 10) + sumOfDigits(n / 10);
    }

    public static int binarySearch(int[] sortedArr, int target, int left, int right) {
        if (left > right) {
            return -1;
        }
        int mid = left + (right - left) / 2;
        if (sortedArr[mid] == target) {
            return mid;
        } else if (sortedArr[mid] > target) {
            return binarySearch(sortedArr, target, left, mid - 1);
        } else {
            return binarySearch(sortedArr, target, mid + 1, right);
        }
    }

    public static void main(String[] args) {
        System.out.println("Factorial of 5       : " + factorial(5));
        System.out.println("Sum of digits (4729) : " + sumOfDigits(4729));

        System.out.print("First 8 Fibonacci    : ");
        for (int i = 0; i < 8; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println();

        int[] sortedNums = {4, 11, 18, 25, 36, 49, 64};
        int target = 36;
        int foundIndex = binarySearch(sortedNums, target, 0, sortedNums.length - 1);
        System.out.println("Binary search for " + target + " -> index " + foundIndex);
    }
}
