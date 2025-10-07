package st_lr3.test.modelTest;

import st_lr3.main.model.Circle;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CircleTest {

    @Test
    void testCalcArea() {
        Circle c = new Circle("Blue", 3);
        assertEquals(Math.PI * 9, c.calcArea(), 0.0001);
    }

    @Test
    void testInvalidRadius() {
        assertThrows(IllegalArgumentException.class, () -> new Circle("Yellow", 0));
    }
}