/**
 * PalindromeCheck.java
 * Checks whether strings (including alphanumeric phrases) and integers are palindromes.
 */
public class PalindromeCheck {
    public static boolean isStringPalindrome(String text) {
        String cleaned = text.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int left = 0;
        int right = cleaned.length() - 1;

        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static boolean isNumberPalindrome(int number) {
        if (number < 0) {
            return false;
        }
        int original = number;
        int reversed = 0;
        while (number > 0) {
            reversed = reversed * 10 + (number % 10);
            number /= 10;
        }
        return original == reversed;
    }

    public static void main(String[] args) {
        String[] testStrings = {"racecar", "A man, a plan, a canal: Panama", "interview"};
        for (String str : testStrings) {
            System.out.println("\"" + str + "\" -> Palindrome? " + isStringPalindrome(str));
        }

        int[] testNumbers = {121, 12321, 456};
        for (int num : testNumbers) {
            System.out.println(num + " -> Palindrome? " + isNumberPalindrome(num));
        }
    }
}
