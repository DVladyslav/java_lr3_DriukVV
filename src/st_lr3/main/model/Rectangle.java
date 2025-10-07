package st_lr3.main.model;

public class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(String color, double length, double width) {
        super(color);
        if (length <= 0 || width <= 0) {
            throw new IllegalArgumentException("The sides of the rectangle should be larger than 0");
        }
        if (length < width){
            throw new IllegalArgumentException("The length of the rectangle should be larger than its width");
        }
        this.length = length;
        this.width = width;
    }

    public double getLength() { return length; }
    public void setLength(double length) {
        if (length <= 0) throw new IllegalArgumentException("The length should be > 0");
        this.length = length;
    }
    public double getWidth() { return width; }
    public void setWidth(double width) {
        if (width <= 0) throw new IllegalArgumentException("The width should be > 0");
        this.width = width;
    }

    @Override
    public double calcArea() {
        return length * width;
    }
    @Override
    public void draw() {
        System.out.println("Drawing a rectangle with such parameters: color - " + getShapeColor() +"; sides - length=" + length + ", width=" + width);
    }

    @Override
    public String toString() {
        return "Rectangle[color=" +  getShapeColor() + ", length=" + length + ", width=" +  width +
                ", area=" + String.format(java.util.Locale.US, "%.4f", calcArea()) + "]";
    }
}
