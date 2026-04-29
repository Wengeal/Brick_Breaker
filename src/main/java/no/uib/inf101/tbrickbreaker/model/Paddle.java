package no.uib.inf101.tbrickbreaker.model;

import java.awt.Rectangle;

/**
 * Represents the paddle in the Brick Breaker game.
 * The paddle can move left and right and is used to bounce the ball.
 */
public class Paddle {
    private Rectangle shape;
    private int speed;

    /**
     * Constructs a Paddle with the specified position, size, and speed.
     *
     * @param x The x-coordinate of the paddle.
     * @param y The y-coordinate of the paddle.
     * @param width The width of the paddle.
     * @param height The height of the paddle.
     * @param speed The movement speed of the paddle.
     */
    public Paddle(int x, int y, int width, int height, int speed) {
        shape = new Rectangle(x, y, width, height);
        this.speed = speed;
    }

    /**
     * Moves the paddle to the left by its speed.
     */
    public void moveLeft() {
        shape.x -= speed;
    }

    /**
     * Moves the paddle to the right, within the given boundary.
     *
     * @param rightBound The right edge of the game screen.
     */
    public void moveRight(int rightBound) {
        if (shape.x + shape.width + speed <= rightBound) {
            shape.x += speed;
        }
    }

    /**
     * Returns the current shape of the paddle.
     *
     * @return A Rectangle representing the paddle.
     */
    public Rectangle getShape() {
        return shape;
    }

    /**
     * Increases the paddle's movement speed.
     *
     * @param amount The amount to increase the speed by.
     */
    public void increaseSpeed(int amount) {
        if(amount<=0){
            throw new IllegalArgumentException("amount must be positive");
        }
        this.speed += amount;
    }
}


