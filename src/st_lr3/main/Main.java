package st_lr3.main;

import st_lr3.main.model.*;
import st_lr3.main.utility.IShapeFactory;
import st_lr3.main.view.ShapeView;
import st_lr3.main.controller.ShapeController;
import st_lr3.main.utility.ShapeFactory;

public class Main {
    public static void main(String[] args) {
        IShapeFactory factory = new ShapeFactory();
        Shape[] shapes = factory.createShapes(10);
        ShapeView view = new ShapeView();
        ShapeController controller = new ShapeController(shapes, view);

        controller.drawAllShapes();
        controller.showAll();
        controller.showTotalArea();
        controller.showTotalAreaByType(Rectangle.class);
        controller.showTotalAreaByType(Triangle.class);
        controller.showTotalAreaByType(Circle.class);
        controller.sortByArea();
        controller.sortByColor();
    }
}
