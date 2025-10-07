package st_lr3.test.utilityTest;

import st_lr3.main.utility.*;
import org.junit.jupiter.api.Test;
import st_lr3.main.model.Shape;
import static org.junit.jupiter.api.Assertions.*;

class ShapeFactoryTest {

    @Test
    void testGenerateShapesCount() {
        IShapeFactory factory = new ShapeFactory();
        Shape[] shapes = factory.createShapes(5);
        assertEquals(5, shapes.length);
        assertNotNull(shapes[0]);
    }

    @Test
    void testShapeColorsNotNull() {
        IShapeFactory factory = new ShapeFactory();
        Shape[] shapes = factory.createShapes(3);
        for (Shape s : shapes) {
            assertNotNull(s.getShapeColor());
        }
    }
}