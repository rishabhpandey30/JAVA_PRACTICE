import java.util.Arrays;

/**
 * ReverseArray.java
 * Demonstrates in-place array reversal using the two-pointer technique.
 */
public class ReverseArray {
    public static void reverseInPlace(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50, 60};
        System.out.println("Before Reverse: " + Arrays.toString(numbers));

        reverseInPlace(numbers);
        System.out.println("After Reverse : " + Arrays.toString(numbers));
    }
}
