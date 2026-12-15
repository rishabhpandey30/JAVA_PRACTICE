/**
 * StringOperations.java
 * Demonstrates essential String methods, vowel counting, and StringBuilder usage.
 */
public class StringOperations {
    public static int countVowels(String text) {
        int count = 0;
        String lower = text.toLowerCase();
        for (int i = 0; i < lower.length(); i++) {
            char ch = lower.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        return count;
    }

    public static String reverseWords(String sentence) {
        String[] words = sentence.trim().split("\\s+");
        StringBuilder result = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            result.append(words[i]);
            if (i > 0) {
                result.append(" ");
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String phrase = "  Java Placement Preparation  ";
        String trimmed = phrase.trim();

        System.out.println("Trimmed        : '" + trimmed + "'");
        System.out.println("Length         : " + trimmed.length());
        System.out.println("Uppercase      : " + trimmed.toUpperCase());
        System.out.println("Substring(0,4) : " + trimmed.substring(0, 4));
        System.out.println("Contains 'Java': " + trimmed.contains("Java"));
        System.out.println("Vowel Count    : " + countVowels(trimmed));
        System.out.println("Reversed Words : '" + reverseWords(trimmed) + "'");
    }
}
