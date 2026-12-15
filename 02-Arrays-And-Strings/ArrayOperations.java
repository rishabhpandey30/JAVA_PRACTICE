import java.util.Arrays;

/**
 * ArrayOperations.java
 * Demonstrates common 1D array operations: traversal, min/max, sum, linear search, and sorting.
 */
public class ArrayOperations {
    public static int findMax(int[] numbers) {
        int max = numbers[0];
        for (int num : numbers) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    public static int findMin(int[] numbers) {
        int min = numbers[0];
        for (int num : numbers) {
            if (num < min) {
                min = num;
            }
        }
        return min;
    }

    public static int linearSearch(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static double calculateAverage(int[] numbers) {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return (double) sum / numbers.length;
    }

    public static void main(String[] args) {
        int[] scores = {78, 92, 65, 88, 95, 71};

        System.out.println("Original Array : " + Arrays.toString(scores));
        System.out.println("Minimum Score  : " + findMin(scores));
        System.out.println("Maximum Score  : " + findMax(scores));
        System.out.printf("Average Score  : %.2f%n", calculateAverage(scores));

        int target = 88;
        int index = linearSearch(scores, target);
        System.out.println("Index of " + target + "    : " + index);

        Arrays.sort(scores);
        System.out.println("Sorted Array   : " + Arrays.toString(scores));
    }
}
