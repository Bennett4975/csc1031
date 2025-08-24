// Abstract class Shape
abstract class Shape {
    protected String color;

    Shape(String color) {
        this.color = color;
    }

    abstract double getArea();

    void displayColor() {
        System.out.println("Shape color: " + this.color);
    }
}

// Subclass Circle
class Circle extends Shape {
    private double radius;

    // Constructor
    Circle(String color, double radius) {
    super(color);
    this.radius = radius;
    }

    @Override
    double getArea() {
        if (this.radius <= 0) {
            return 0;
        }
        return Math.PI * Math.pow(this.radius, 2);
    }
}

// Subclass Rectangle
class Rectangle extends Shape {
    private double width;
    private double height;
    // Constructor
    Rectangle(String color, double width, double height) {
        super(color);
        this.width = width;
        this.height = height;
    }

    @Override
    double getArea() {
        if (this.width <= 0 || this.height <= 0) {
            return 0;
        }
        return this.width * this.height;
    }
}
