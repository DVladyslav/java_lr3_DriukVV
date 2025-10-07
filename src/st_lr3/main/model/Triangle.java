package st_lr3.main.model;

public class Triangle extends Shape{
    private double a;
    private double b;
    private double c;

    public Triangle(String color, double a, double b, double c) {
        super(color);
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalArgumentException("The sides of the triangle should be > 0");
        }
        if (!isValidTriangle(a, b, c)) {
            throw new IllegalArgumentException("Incorrect sides: do not form a triangle");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getA() { return a; }
    public void setA(double a) {
        if (a <= 0) throw new IllegalArgumentException("Side a must be > 0");
        if (!isValidTriangle(a, this.b, this.c))
            throw new IllegalArgumentException("Invalid triangle sides");
        this.a = a;
    }
    public double getB() { return b; }
    public void setB(double b) {
        if (b <= 0) throw new IllegalArgumentException("Side b must be > 0");
        if (!isValidTriangle(this.a, b, this.c))
            throw new IllegalArgumentException("Invalid triangle sides");
        this.b = b;
    }
    public double getC() { return c; }
    public void setC(double c) {
        if (c <= 0) throw new IllegalArgumentException("Side c must be > 0");
        if (!isValidTriangle(this.a, this.b, c))
            throw new IllegalArgumentException("Invalid triangle sides");
        this.c = c;
    }

    private boolean isValidTriangle(double a, double b, double c) {
        return (a + b > c) && (a + c > b) && (b + c > a);
    }

    @Override
    public double calcArea() {
        double p = (a + b + c) / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    @Override
    public void draw() {
        System.out.println("Drawing a triangle with such parameters: color - " + getShapeColor() +
                "; sides - a=" + a + ", b=" + b + ", c=" + c);
    }

    @Override
    public String toString() {
        return "Triangle[color=" + getShapeColor() +
                ", a=" + a + ", b=" + b + ", c=" + c +
                ", area=" + String.format(java.util.Locale.US, "%.4f", calcArea()) + "]";
    }
}
