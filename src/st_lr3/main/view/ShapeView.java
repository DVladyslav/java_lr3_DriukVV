package st_lr3.main.view;

import st_lr3.main.model.Shape;

public class ShapeView {
    public void displayShapes(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) {
            System.out.println("No shapes to display.");
            return;
        }
        System.out.println("\nList of shapes:");
        for (Shape s : shapes) {
            System.out.println(" - " + s);
        }
    }
    public void displayMessage(String msg) {
        if (msg == null) msg = "No message provided";
        System.out.println(msg);
    }
    public void displayDrawing(Shape shape) {
        if (shape == null) return;
        shape.draw();
    }
}
