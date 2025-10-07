package st_lr3.test.modelTest;

import st_lr3.main.model.Triangle;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TriangleTest {

    @Test
    void testCalcArea() {
        Triangle t = new Triangle("Green", 3, 4, 5);
        assertEquals(6.0, t.calcArea(), 0.0001);
    }

    @Test
    void testInvalidTriangle() {
        assertThrows(IllegalArgumentException.class, () -> new Triangle("Black", 1, 2, 10));
    }
}