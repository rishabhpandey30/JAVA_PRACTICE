import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * WriteFile.java
 * Demonstrates writing structured text data to a file using try-with-resources and BufferedWriter.
 */
public class WriteFile {
    public static void main(String[] args) {
        String fileName = "student_report.txt";
        String[] lines = {
            "Placement Preparation Report",
            "----------------------------",
            "1. Arrays & Strings  : Completed",
            "2. OOP Concepts      : Completed",
            "3. Collections       : In Progress"
        };

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Successfully wrote report to: " + fileName);
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
