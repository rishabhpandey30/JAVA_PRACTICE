import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * ReadFile.java
 * Demonstrates reading a text file line-by-line with BufferedReader.
 * Creates a sample input file automatically if it does not exist yet so the program runs standalone.
 */
public class ReadFile {
    private static void ensureSampleFileExists(String fileName) throws IOException {
        File file = new File(fileName);
        if (!file.exists()) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                writer.write("Java Basics\n");
                writer.write("Object-Oriented Programming\n");
                writer.write("Collections Framework\n");
            }
        }
    }

    public static void main(String[] args) {
        String fileName = "sample_notes.txt";
        try {
            ensureSampleFileExists(fileName);
            try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
                String line;
                int lineNumber = 1;
                System.out.println("Reading contents of " + fileName + ":");
                while ((line = reader.readLine()) != null) {
                    System.out.println(lineNumber + ": " + line);
                    lineNumber++;
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
