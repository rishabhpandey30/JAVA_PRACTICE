import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * HashSetExample.java
 * Demonstrates deduplicating an array and performing union and intersection with HashSet.
 */
public class HashSetExample {
    public static void main(String[] args) {
        Integer[] rawIds = {101, 102, 103, 101, 104, 102, 105};
        Set<Integer> uniqueIds = new HashSet<>(Arrays.asList(rawIds));
        System.out.println("Unique IDs: " + uniqueIds);

        Set<String> backendSkills = new HashSet<>(Arrays.asList("Java", "SQL", "Docker", "Git"));
        Set<String> frontendSkills = new HashSet<>(Arrays.asList("JavaScript", "React", "Git", "CSS"));

        // Intersection (common skills)
        Set<String> commonSkills = new HashSet<>(backendSkills);
        commonSkills.retainAll(frontendSkills);
        System.out.println("Common Skills: " + commonSkills);

        // Union (all skills)
        Set<String> allSkills = new HashSet<>(backendSkills);
        allSkills.addAll(frontendSkills);
        System.out.println("All Skills   : " + allSkills);
    }
}
