package no.uib.inf101.tbrickbreaker.model;

import java.awt.Rectangle;

/**
 * Represents a single brick in the Brick Breaker game.
 * Each brick has a rectangular shape and can be hit by the ball.
 */
public class Brick {
    private final Rectangle shape;

    /**
     * Constructs a new Brick with the specified position and size.
     *
     * @param x The x-coordinate of the brick.
     * @param y The y-coordinate of the brick.
     * @param width The width of the brick.
     * @param height The height of the brick.
     */
    public Brick(int x, int y, int width, int height) {
        shape = new Rectangle(x, y, width, height);
    }

    /**
    * Returns the shape of the brick used for rendering and collision detection.
    *
    * @return A Rectangle representing the brick's shape.
    */
    public Rectangle getShape() {
        return shape;
    }

}

