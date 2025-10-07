package st_lr3.test.modelTest;

import st_lr3.main.model.Rectangle;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RectangleTest {

    @Test
    void testCalcArea() {
        Rectangle r = new Rectangle("Red", 10, 5);
        assertEquals(50.0, r.calcArea(), 0.0001);
    }

    @Test
    void testInvalidLength() {
        assertThrows(IllegalArgumentException.class, () -> new Rectangle("Blue", -5, 3));
    }

    @Test
    void testInvalidWidth() {
        assertThrows(IllegalArgumentException.class, () -> new Rectangle("Blue", 5, 0));
    }

    @Test
    void testToStringFormat() {
        Rectangle r = new Rectangle("Red", 10, 5);
        String text = r.toString();
        assertTrue(text.contains("Rectangle"));
        assertTrue(text.contains("color=Red"));
    }
}