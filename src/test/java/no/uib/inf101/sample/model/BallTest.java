package no.uib.inf101.sample.model;

import no.uib.inf101.tbrickbreaker.model.Ball;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.geom.Ellipse2D;

public class BallTest {

    private Ball ball;

    @BeforeEach
    public void setUp() {
        ball = new Ball(100, 100, 15);
        ball.setDirection(2.0, 3.0);
    }

    @Test
    public void testMove() {
        double startX = ball.getShape().getX();
        double startY = ball.getShape().getY();

        ball.move();

        assertEquals(startX + 2.0, ball.getShape().getX(), 0.001);
        assertEquals(startY + 3.0, ball.getShape().getY(), 0.001);
    }

    @Test
    public void testReverseX() {
        ball.reverseX();
        assertEquals(-2.0, ball.getXDir(), 0.001);
    }

    @Test
    public void testReverseY() {
        ball.reverseY();
        assertEquals(-3.0, ball.getYDir(), 0.001);
    }

    @Test
    public void testSetPosition() {
        ball.setPosition(50, 60);
        Ellipse2D.Double shape = ball.getShape();
        assertEquals(50, shape.getX(), 0.001);
        assertEquals(60, shape.getY(), 0.001);
    }

    @Test
    public void testSetDirection() {
        ball.setDirection(5.0, -4.0);
        assertEquals(5.0, ball.getXDir(), 0.001);
        assertEquals(-4.0, ball.getYDir(), 0.001);
    }

    @Test
    public void testIncreaseSpeed() {
        double originalSpeed = Math.hypot(ball.getXDir(), ball.getYDir());
        ball.increaseSpeed(1.5);
        double newSpeed = Math.hypot(ball.getXDir(), ball.getYDir());
        assertTrue(newSpeed > originalSpeed);
    }

    @Test
    public void testLimitSpeed() {
        ball.setDirection(3.0, 4.0); // hastighet = 5.0 (3-4-5 trekant)
        ball.increaseSpeed(2.0);     // hastighet blir 10.0
        ball.limitSpeed(5.0);        // skal ned til 5.0
    
        double speed = Math.hypot(ball.getXDir(), ball.getYDir());
        assertEquals(5.0, speed, 0.001);  // tillat liten feilmargin
    }
    
    @Test
    public void testBallMovesCorrectly() {
        Ball b = new Ball(100, 100, 15);
        b.setDirection(2, -3);
        b.move();
        assertEquals(102, b.getShape().getX(), 0.001);
        assertEquals(97, b.getShape().getY(), 0.001);
    }

    @Test
    public void testDirectionReversal() {
        Ball b = new Ball(0, 0, 15);
        b.setDirection(1, 1);
        b.reverseX();
        b.reverseY();
        assertEquals(-1, b.getXDir(), 0.001);
        assertEquals(-1, b.getYDir(), 0.001);
    }
}



