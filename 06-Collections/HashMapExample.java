import java.util.HashMap;
import java.util.Map;

/**
 * HashMapExample.java
 * Demonstrates HashMap CRUD operations and a classic interview pattern:
 * counting word frequencies in a sentence.
 */
public class HashMapExample {
    public static void main(String[] args) {
        String sentence = "java collections make java problem solving clean and java fast";
        String[] words = sentence.split(" ");

        Map<String, Integer> wordCount = new HashMap<>();
        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        System.out.println("Word Frequencies:");
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        // Lookup with default
        System.out.println("Count of 'python': " + wordCount.getOrDefault("python", 0));
    }
}
