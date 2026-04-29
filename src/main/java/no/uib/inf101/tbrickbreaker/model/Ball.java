package no.uib.inf101.tbrickbreaker.model;

import java.awt.geom.Ellipse2D;

/**
 * The Ball class represents a circular ball object in the game.
 * It maintains the position, shape, and movement direction of the ball.
 */
public class Ball {
    private final Ellipse2D.Double shape;
    private double xDir;
    private double yDir;

    /**
     * Constructs a new Ball at the given position with the specified diameter.
     *
     * @param x The initial x-coordinate of the ball.
     * @param y The initial y-coordinate of the ball.
     * @param diameter The diameter of the ball.
     */
    public Ball(int x, int y, int diameter) {
        shape = new Ellipse2D.Double(x, y, diameter, diameter);
        this.xDir = 1;
        this.yDir = -1;
    }

    /**
     * Moves the ball by adding its current direction to its position.
     */
    public void move() {
        shape.x += xDir;
        shape.y += yDir;
    }

    /**
     * Reverses the horizontal direction of the ball.
     */
    public void reverseX() {
        xDir = -xDir;
    }

    /**
     * Reverses the vertical direction of the ball.
     */
    public void reverseY() {
        yDir = -yDir;
    }

    /**
     * Returns the shape of the ball as an Ellipse2D object.
     *
     * @return The shape of the ball.
     */
    public Ellipse2D.Double getShape() {
        return shape;
    }

    /**
     * Sets the position of the ball.
     *
     * @param x The new x-coordinate.
     * @param y The new y-coordinate.
     */
    public void setPosition(int x, int y) {
        shape.x = x;
        shape.y = y;
    }

    /**
     * @return The current horizontal direction.
     */
    public double getXDir() {
        return xDir;
    }

    /**
     * @return The current vertical direction.
     */
    public double getYDir() {
        return yDir;
    }

    /**
     * Sets both the horizontal and vertical directions of the ball.
     *
     * @param xDir New horizontal direction.
     * @param yDir New vertical direction.
     */
    public void setDirection(double xDir, double yDir) {
        this.xDir = xDir;
        this.yDir = yDir;
    }

    /**
     * Increases the speed of the ball by multiplying its direction values by a factor.
     *
     * @param factor The speed increase factor.
     */
    public void increaseSpeed(double factor) {
        xDir *= factor;
        yDir *= factor;
    }

    /**
     * Limits the speed of the ball to a maximum value.
     *
     * @param max The maximum allowed speed.
     */
    public void limitSpeed(double max) {
        double speed = Math.sqrt(xDir * xDir + yDir * yDir);
        if (speed > max) {
            double scale = max / speed;
            xDir *= scale;
            yDir *= scale;
        }
  }
    /**
     * Calculates and returns the current speed of the ball.
     * The speed is based on the x and y direction components.
     *
     * @return the magnitude of the ball's velocity vector
     */
    public double getSpeed() {
        return Math.sqrt(xDir * xDir + yDir * yDir);}
    }







