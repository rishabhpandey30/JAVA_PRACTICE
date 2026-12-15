import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * ArrayListExample.java
 * Demonstrates creating, updating, filtering, and sorting an ArrayList.
 */
public class ArrayListExample {
    public static void main(String[] args) {
        List<String> companies = new ArrayList<>();
        companies.add("Google");
        companies.add("Microsoft");
        companies.add("Amazon");
        companies.add("Atlassian");

        System.out.println("Target Companies: " + companies);

        // Insert at index and update
        companies.add(1, "Adobe");
        companies.set(3, "Flipkart");
        System.out.println("Updated List    : " + companies);

        // Check presence and remove
        System.out.println("Contains Adobe? : " + companies.contains("Adobe"));
        companies.remove("Flipkart");

        // Sort alphabetically
        Collections.sort(companies);
        System.out.println("Sorted List     : " + companies);
        System.out.println("Total Count     : " + companies.size());
    }
}
