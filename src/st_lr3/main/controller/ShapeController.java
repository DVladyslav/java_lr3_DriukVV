package st_lr3.main.controller;

import st_lr3.main.model.*;
import st_lr3.main.view.ShapeView;

import java.util.Arrays;
import java.util.Comparator;

public class ShapeController {
    private Shape[] shapes;
    private ShapeView view;

    public ShapeController(Shape[] shapes, ShapeView view) {
        if (shapes == null || view == null) {
            throw new IllegalArgumentException("Shapes array and view cannot be null.");
        }
        this.shapes = shapes;
        this.view = view;
    }
    public void drawAllShapes() {
        if (shapes == null || shapes.length == 0) {
            view.displayMessage("No shapes to draw.");
            return;
        }
        view.displayMessage("\nDrawing all shapes during generation:");
        for (Shape s : shapes) {
            view.displayDrawing(s);
        }
    }

    public void showAll() {
        if (shapes == null || shapes.length == 0) {
            view.displayMessage("No shapes to display.");
            return;
        }
        view.displayShapes(shapes);
    }

    public void showTotalArea() {
        if (shapes == null || shapes.length == 0) {
            view.displayMessage("No shapes to calculate.");
            return;
        }
        double total = 0;
        for (Shape s : shapes) {
            total += s.calcArea();
        }
        view.displayMessage("\nTotal area of all shapes = " + String.format(java.util.Locale.US, "%.4f", total));
    }


    public void showTotalAreaByType(Class<?> clazz) {
        if (shapes == null || shapes.length == 0) {
            view.displayMessage("No shapes to calculate.");
            return;
        }
        double total = 0;
        for (Shape s : shapes) {
            if (clazz.isInstance(s)) {
                total += s.calcArea();
            }
        }
        view.displayMessage("\nTotal area of " + clazz.getSimpleName() + "s = " + String.format(java.util.Locale.US, "%.4f", total));
    }


    public void sortByArea() {
        if (shapes == null || shapes.length == 0) {
            view.displayMessage("No shapes to sort.");
            return;
        }
        Arrays.sort(shapes, Comparator.comparingDouble(Shape::calcArea));
        view.displayMessage("\nShapes sorted by area:");
        showAll();
    }


    public void sortByColor() {
        if (shapes == null || shapes.length == 0) {
            view.displayMessage("No shapes to sort.");
            return;
        }
        Arrays.sort(shapes, Comparator.comparing(Shape::getShapeColor));
        view.displayMessage("\nShapes sorted by color:");
        showAll();
    }

}
