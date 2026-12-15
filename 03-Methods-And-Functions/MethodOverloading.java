/**
 * MethodOverloading.java
 * Demonstrates compile-time polymorphism using overloaded methods with different
 * parameter counts and types.
 */
public class MethodOverloading {
    public static int calculateArea(int side) {
        return side * side;
    }

    public static int calculateArea(int length, int width) {
        return length * width;
    }

    public static double calculateArea(double radius) {
        return Math.PI * radius * radius;
    }

    public static void printSummary(String candidate, int score) {
        System.out.println("Candidate: " + candidate + " | Score: " + score);
    }

    public static void printSummary(String candidate, int score, String status) {
        System.out.println("Candidate: " + candidate + " | Score: " + score + " | Status: " + status);
    }

    public static void main(String[] args) {
        System.out.println("Area of square (side=5)         : " + calculateArea(5));
        System.out.println("Area of rectangle (4x7)         : " + calculateArea(4, 7));
        System.out.printf("Area of circle (radius=3.5)     : %.2f%n", calculateArea(3.5));

        printSummary("Riya", 89);
        printSummary("Kabir", 94, "Selected");
    }
}
