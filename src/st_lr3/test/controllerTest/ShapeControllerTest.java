package st_lr3.test.controllerTest;

import st_lr3.main.controller.ShapeController;
import org.junit.jupiter.api.Test;
import st_lr3.main.model.*;
import st_lr3.main.view.ShapeView;
import static org.junit.jupiter.api.Assertions.*;

class ShapeControllerTest {

    @Test
    void testSortByArea() {
        Shape[] shapes = {
                new Rectangle("Red", 10, 5),
                new Rectangle("Blue", 5, 5),
                new Circle("Green", 3)
        };
        ShapeView view = new ShapeView();
        ShapeController controller = new ShapeController(shapes, view);

        controller.sortByArea();

        assertTrue(shapes[0].calcArea() <= shapes[1].calcArea());
        assertTrue(shapes[1].calcArea() <= shapes[2].calcArea());
    }
}
