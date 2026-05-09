public abstract class Shape {

    // Abstract methods
    public abstract double area();

    public abstract double perimeter();
}

public class Rectangle extends Shape {

    // Attributes
    private double length;
    private double width;

    // Constructor
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Area
    @Override
    public double area() {
        return length * width;
    }

    // Perimeter
    @Override
    public double perimeter() {
        return 2 * (length + width);
    }
}

public class Circle extends Shape {

    // Attribute
    private double radius;

    // Constructor
    public Circle(double radius) {
        this.radius = radius;
    }

    // Area
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    // Perimeter
    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }
}

public class TestShape {

    public static void main(String[] args) {

        // Create objects
        Rectangle r1 = new Rectangle(5, 3);
        Circle c1 = new Circle(4);

        // Rectangle
        System.out.println("Rectangle Area: " + r1.area());
        System.out.println("Rectangle Perimeter: " + r1.perimeter());

        // Circle
        System.out.println("Circle Area: " + c1.area());
        System.out.println("Circle Perimeter: " + c1.perimeter());
    }
}
