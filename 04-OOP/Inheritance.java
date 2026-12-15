/**
 * Inheritance.java
 * Demonstrates single and multilevel inheritance using 'extends' and 'super'.
 */
class Employee {
    protected String name;
    protected double baseSalary;

    Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    void showInfo() {
        System.out.println("Employee: " + name + " | Base Salary: " + baseSalary);
    }
}

class SoftwareEngineer extends Employee {
    private String primaryLanguage;

    SoftwareEngineer(String name, double baseSalary, String primaryLanguage) {
        super(name, baseSalary);
        this.primaryLanguage = primaryLanguage;
    }

    @Override
    void showInfo() {
        super.showInfo();
        System.out.println("Role: Software Engineer | Stack: " + primaryLanguage);
    }
}

class SeniorEngineer extends SoftwareEngineer {
    private int teamSize;

    SeniorEngineer(String name, double baseSalary, String primaryLanguage, int teamSize) {
        super(name, baseSalary, primaryLanguage);
        this.teamSize = teamSize;
    }

    void showLeadershipDetails() {
        showInfo();
        System.out.println("Mentoring Team Size: " + teamSize);
    }
}

public class Inheritance {
    public static void main(String[] args) {
        SoftwareEngineer swe = new SoftwareEngineer("Diya", 85000, "Java");
        swe.showInfo();

        System.out.println("---");

        SeniorEngineer senior = new SeniorEngineer("Vikram", 130000, "Java & Spring", 5);
        senior.showLeadershipDetails();
    }
}
