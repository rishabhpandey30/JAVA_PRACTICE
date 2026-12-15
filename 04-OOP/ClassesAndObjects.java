/**
 * ClassesAndObjects.java
 * Demonstrates defining a class with fields and methods, and creating objects.
 */
class Student {
    String name;
    int rollNumber;
    double cgpa;

    void displayProfile() {
        System.out.println("Name: " + name + " | Roll: " + rollNumber + " | CGPA: " + cgpa);
    }

    boolean isEligible(double cutoff) {
        return cgpa >= cutoff;
    }
}

public class ClassesAndObjects {
    public static void main(String[] args) {
        Student student1 = new Student();
        student1.name = "Ananya";
        student1.rollNumber = 101;
        student1.cgpa = 8.6;

        Student student2 = new Student();
        student2.name = "Rohan";
        student2.rollNumber = 102;
        student2.cgpa = 6.8;

        double placementCutoff = 7.5;
        student1.displayProfile();
        System.out.println("Eligible? " + student1.isEligible(placementCutoff));

        student2.displayProfile();
        System.out.println("Eligible? " + student2.isEligible(placementCutoff));
    }
}
