package st_lr3.main.model;

public class Circle extends Shape {
    private double radius;

    public Circle(String color, double radius) {
        super(color);
        if (radius <= 0) {
            throw new IllegalArgumentException("The radius must be > 0");
        }
        this.radius = radius;
    }

    public double getRadius() { return radius; }
    public void setRadius(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("The radius must be > 0");
        }
        this.radius = radius;
    }

    @Override
    public double calcArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a circle with such parameters: color - " + getShapeColor() +
                "; radius - " + "radius=" + radius);
    }

    @Override
    public String toString() {
        return "Circle[color=" + getShapeColor() +
                ", radius=" + radius +
                ", area=" + String.format(java.util.Locale.US, "%.4f", calcArea()) + "]";
    }
}
