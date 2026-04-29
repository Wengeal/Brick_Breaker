package no.uib.inf101.sample.model;

import org.junit.jupiter.api.Test;

import no.uib.inf101.tbrickbreaker.model.Brick;

import java.awt.Rectangle;
import static org.junit.jupiter.api.Assertions.*;

public class BrickTest {
    @Test
    public void testBrickShapeCorrectlyInitialized() {
        Brick brick = new Brick(100, 150, 50, 20);
        Rectangle shape = brick.getShape();
        assertEquals(100, shape.x);
        assertEquals(150, shape.y);
        assertEquals(50, shape.width);
        assertEquals(20, shape.height);
    }
}