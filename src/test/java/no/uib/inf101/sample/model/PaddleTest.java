package no.uib.inf101.sample.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.Rectangle;
import static org.junit.jupiter.api.Assertions.*;

import no.uib.inf101.tbrickbreaker.model.Paddle; // riktig import!

public class PaddleTest {

    private Paddle paddle;

    @BeforeEach
    public void setUp() {
        paddle = new Paddle(100, 500, 80, 10, 10);
    }

    @Test
    public void testInitialShape() {
        Rectangle shape = paddle.getShape();
        assertEquals(100, shape.x);
        assertEquals(500, shape.y);
        assertEquals(80, shape.width);
        assertEquals(10, shape.height);
    }

    @Test
    public void testMoveLeft() {
        paddle.moveLeft();
        assertEquals(90, paddle.getShape().x);
    }

    @Test
    public void testMoveRightWithinBounds() {
        paddle.moveRight(300);
        assertEquals(110, paddle.getShape().x);
    }

    @Test
    public void testMoveRightDoesNotExceedBounds() {
        paddle = new Paddle(250, 500, 80, 10, 10);
        paddle.moveRight(300);
        assertEquals(250, paddle.getShape().x);
    }
}

