/**
 * Abstraction.java
 * Demonstrates abstraction using both an abstract class and an interface.
 */
interface Printable {
    void printSummary();
}

abstract class Shape implements Printable {
    protected String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();

    @Override
    public void printSummary() {
        System.out.printf("%s Area: %.2f%n", name, area());
    }
}

class Rectangle extends Shape {
    private final double width;
    private final double height;

    Rectangle(double width, double height) {
        super("Rectangle");
        this.width = width;
        this.height = height;
    }

    @Override
    double area() {
        return width * height;
    }
}

class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

public class Abstraction {
    public static void main(String[] args) {
        Shape rect = new Rectangle(6.0, 4.0);
        Shape circle = new Circle(3.0);

        rect.printSummary();
        circle.printSummary();
    }
}
