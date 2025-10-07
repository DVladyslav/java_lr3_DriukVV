package st_lr3.main.utility;

import st_lr3.main.model.*;
import java.util.Random;

public class ShapeFactory implements IShapeFactory{

    private static final Random random = new Random();
    private static final String[] colors = {"Red", "Blue", "Green", "Yellow", "Black", "White", "Orange", "Violet", "Cyan", "Pink"};

    @Override
    public Shape[] createShapes(int count) {
        Shape[] shapes = new Shape[count];
        for (int i = 0; i < count; i++) {
            shapes[i] = generateRandomShape();
        }
        return shapes;
    }

    private static Shape generateRandomShape() {
        int shapeType = random.nextInt(3);
        String color = colors[random.nextInt(colors.length)];

        switch (shapeType) {
            case 0: // Rectangle
                double length = round(randomInRange(3, 13));
                double width = round(randomInRange(3, length));
                return new Rectangle(color, length, width);

            case 1: // Triangle
                double a = round(randomInRange(2, 8));
                double b = round(randomInRange(2, 8));
                double c = round(randomInRange(2, 8));
                if (a + b <= c || a + c <= b || b + c <= a) {
                    c = round(Math.abs(a - b) + 0.5);
                }
                return new Triangle(color, a, b, c);

            case 2: // Circle
                double radius = round(randomInRange(2, 10));
                return new Circle(color, radius);

            default:
                throw new IllegalStateException("Unexpected shape type");
        }
    }

    private static double randomInRange(double min, double max) {
        return min + random.nextDouble() * (max - min);
    }

    private static double round(double value) {
        double scale = Math.pow(10, 2);
        return Math.round(value * scale) / scale;
    }
}
