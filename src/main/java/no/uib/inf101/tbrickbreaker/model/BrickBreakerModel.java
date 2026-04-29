package no.uib.inf101.tbrickbreaker.model;

import java.awt.Color;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;
import no.uib.inf101.grid.Grid;
import no.uib.inf101.grid.IGrid;
import no.uib.inf101.tbrickbreaker.controller.ControllableBrickModel;
import no.uib.inf101.tbrickbreaker.midi.SoundPlayer;

/**
 * Represents the main game logic and state for the Brick Breaker game
 * Manages paddle, balls, bricks, scoring, levels, and background particles
 */
public class BrickBreakerModel implements ControllableBrickModel {
    private final int width;
    private final int height;
    private final int paddleWidth = 80;
    private final int paddleHeight = 10;
    private static final int BALL_SIZE = 15;
    private final int paddleSpeed = 10;
    private boolean paddleSpeedIncreased = false;
    private Brick lastHitBrick = null;
    private Paddle paddle;
    private List<Brick> bricks;
    private List<Ball> balls;
    private boolean gameRunning;
    private boolean paused;
    private int score;
    private int removeDelay = 0;
    private int level = 1;
    private int ballSpeed = 40;
    private boolean gameWon;
    private boolean startScreen = true;
    private final IGrid grid;
    private final int gridRows;
    private final int gridCols;
    private int bricksHitCount = 0;
    private static final int MAX_PADDLE_WIDTH = 200;

    /**
     * Constructs a new BrickBreakerModel with the specified width and height.
     * Initializes the game grid, paddle, ball, and other components.
     * 
     * @param width  the width of the game area
     * @param height height of the game area
     */
    public BrickBreakerModel(int width, int height) {
        this.width = width;
        this.height = height;
        this.gridRows = height / 30;
        this.gridCols = width / 30;
        this.grid = new Grid(gridRows, gridCols);
        init();
    }

    private void init() {
        this.paddle = new Paddle(width / 2 - paddleWidth / 2, height - paddleHeight - 50,
                paddleWidth, paddleHeight, paddleSpeed);
        this.balls = new ArrayList<>();
        Ball initialBall = new Ball(width / 2 - BALL_SIZE / 2, height / 2 - BALL_SIZE / 2, BALL_SIZE);
        balls.add(initialBall);
        this.bricks = new ArrayList<>();
        this.paused = true;
        this.gameRunning = false;
        this.score = 0;
        this.gameWon = false;
        this.bricksHitCount = 0;
        this.paddleSpeedIncreased = false;

        grid.fill(Color.PINK);
        generateBricks(6, 12);
    }

    private void generateBricks(int numRows, int numCols) {
        bricks.clear();

        int padding = 20;
        int spaceBetween = 5;

        int totalSpacingX = spaceBetween * (numCols - 1);
        int totalSpacingY = spaceBetween * (numRows - 1);

        int availableWidth = width - 2 * padding - totalSpacingX;
        int availableHeight = height / 2 - 2 * padding - totalSpacingY;

        int brickWidth = availableWidth / numCols;
        int brickHeight = availableHeight / (numRows * 2);

        for (int row = 0; row < numRows; row++) {
            for (int col = 0; col < numCols; col++) {
                int x = padding + col * (brickWidth + spaceBetween);
                int y = 80 + row * (brickHeight + spaceBetween);
                bricks.add(new Brick(x, y, brickWidth, brickHeight));
            }
        }
    }

    @Override
    public void movePaddleLeft() {
        if (paddle.getShape().x > 0) {
            paddle.moveLeft();
        }
    }

    @Override
    public void movePaddleRight() {
        paddle.moveRight(width);
    }

    /**
     * Moves all balls and handles collisions with paddle, bricks,
     * walls and game boundaries.
     *
     * Side effects:
     * - Updates ball positions
     * - May change score and game state
     * - May remove bricks
     */
    public void moveBall() {
        if (!paused && gameRunning) {
            for (Ball ball : balls) {
                ball.move();
                handlePaddleCollision(ball);
                handleBrickCollision(ball);
                handleWallCollision(ball);
                handleOutOfBounds(ball);
            }

            handleBrickRemovalDelay();
            handlePowerUps();
        }
    }

    private void handlePaddleCollision(Ball ball) {
        if (ball.getShape().intersects(paddle.getShape())) {
            handleCollision(ball, paddle.getShape());
            SoundPlayer.playSound("/paddle_bounce.wav");
        }
    }

    private void handleBrickCollision(Ball ball) {
        for (Brick brick : bricks) {
            if (ball.getShape().intersects(brick.getShape())) {
                lastHitBrick = brick;
                removeDelay = 3;

                handleCollision(ball, brick.getShape());

                score += 10;
                bricksHitCount++;

                if (bricksHitCount % 5 == 0) {
                    Rectangle shape = paddle.getShape();
                    int newWidth = shape.width + 20;

                    if (newWidth <= MAX_PADDLE_WIDTH) {
                        shape.width = newWidth;
                    }

                    ball.increaseSpeed(1.10);
                    ball.limitSpeed(7.0);
                }
                break;
            }
        }
    }

    /**
     * Handles collision between a ball and a rectangular object
     * (e.g. paddle or brick) by reversing direction and adjusting position.
     *
     * @param ball the ball involved in the collision
     * @param rect the rectangle the ball collides with
     */
    private void handleCollision(Ball ball, Rectangle rect) {
        Rectangle ballRect = ball.getShape().getBounds();

        double ballCenterX = ballRect.getCenterX();
        double ballCenterY = ballRect.getCenterY();

        double left = rect.getX();
        double right = rect.getX() + rect.getWidth();
        double top = rect.getY();
        double bottom = rect.getY() + rect.getHeight();

        double overlapLeft = ballCenterX - left;
        double overlapRight = right - ballCenterX;
        double overlapTop = ballCenterY - top;
        double overlapBottom = bottom - ballCenterY;

        if (Math.min(overlapLeft, overlapRight) < Math.min(overlapTop, overlapBottom)) {
            // Horizontal collision
            ball.reverseX();

            if (overlapLeft < overlapRight) {
                ball.getShape().x = rect.x - ball.getShape().width;
            } else {
                ball.getShape().x = rect.x + rect.width;
            }

        } else {
            // Vertical collision
            ball.reverseY();

            if (overlapTop < overlapBottom) {
                ball.getShape().y = rect.y - ball.getShape().height;
            } else {
                ball.getShape().y = rect.y + rect.height;
            }
        }
    }

    private void handleWallCollision(Ball ball) {
        if (ball.getShape().getX() <= 0 || ball.getShape().getX() >= width - BALL_SIZE) {
            ball.reverseX();
        }
        if (ball.getShape().getY() <= 0) {
            ball.reverseY();
        }
    }

    private void handleOutOfBounds(Ball ball) {
        if (ball.getShape().getY() >= height) {
            gameRunning = false;
            gameOver();
        }
    }

    private void handleBrickRemovalDelay() {
        if (lastHitBrick != null) {
            removeDelay--;
            if (removeDelay <= 0) {
                bricks.remove(lastHitBrick);
                lastHitBrick = null;
            }
        }
    }

    private void handlePowerUps() {
        if (bricksHitCount >= 7 && !paddleSpeedIncreased) {
            if (balls.size() == 1) {
                addNewBall();
            }
            increasePaddleSpeed(5);
            paddleSpeedIncreased = true;
        }
    }


    private void increasePaddleSpeed(int amount) {
        paddle.increaseSpeed(amount);
    }

    private void addNewBall() {
        Ball secondBall = new Ball(width / 2 - BALL_SIZE / 2, height / 2 - BALL_SIZE / 2, BALL_SIZE);
        secondBall.setDirection(Math.random() > 0.5 ? 1 : -1, -1); // Gi den litt tilfeldig retning
        balls.add(secondBall);
    }

    /**
     * Places all balls above the paddle at the start of a round.
     *
     * Side effects:
     * - Updates the position of all balls in this model
     */
    public void initializeBallPosition() {
        for (Ball ball : balls) {
            ball.setPosition(paddle.getShape().x + paddle.getShape().width / 2 - BALL_SIZE / 2,
                    paddle.getShape().y - BALL_SIZE);
        }
    }

    @Override
    public void startGameFromStartScreen() {
        startScreen = false;
        paused = false;
        startGame();
    }

    /**
     * Starts the game by initializing ball positions
     * and setting gameRunning to true.
     */
    public void startGame() {
        initializeBallPosition();
        gameRunning = true;
    }

    @Override
    public void restartGame() {
        level = 1;
        score = 0;
        init();
        startGame();
    }

    /** Checks whether the current level is completed. */
    public void checkLevelCompletion() {
        if (level == 3) {
            if (bricks.isEmpty()) {
                gameWon = true;
                gameRunning = false;
            }
        } else if (bricks.isEmpty()) {
            goToNextLevel();
        }
    }

    /** Advances to the next level by increasing difficulty. */
    public void goToNextLevel() {
        level++;
        ballSpeed++;
        if (level > 3) {
            gameRunning = false;
        } else {
            generateBricks(5 + level, 12);
            initializeBallPosition();
        }
    }

    @Override
    public void togglePause() {
        paused = !paused;
    }

    /**
     * End the current game.
     * Side effects:
     * - Sets the game state to not running
     * - Affects the result of isGameOver()
     */
    public void gameOver() {
        gameRunning = false;
    }

    /**
     * @return the last hit Brick, or null if none
     */
    public Brick getLastHitBrick() {
        return lastHitBrick;
    }

    /**
     * @return the current paddle instance
     */
    public Paddle getPaddle() {
        return paddle;
    }

    /**
     * @return list of remaining bricks
     */
    public List<Brick> getBricks() {
        return bricks;
    }

    /**
     * @return true if running, false otherwise
     */
    public boolean isGameRunning() {
        return gameRunning;
    }

    
    @Override
    public boolean isPaused() {
        return paused;
    }

    /**
     * @return the current score
     */
    public int getScore() {
        return score;
    }

    /**
     * @return the game level
     */
    public int getLevel() {
        return level;
    }

    @Override
    public boolean isStartScreen() {
        return startScreen;
    }

    /**
     * @return true if level is completed
     */
    public boolean isLevelCompleted() {
        return bricks.isEmpty();
    }

    /**
     * @return true if game over, false otherwise
     */
    public boolean isGameOver() {
        return !gameRunning && !gameWon && !startScreen;
    }

    /**
     * @return true if game was won
     */
    public boolean isGameWon() {
        return gameWon;
    }

    /**
     * @param gameWon true to mark the game as won
     */
    public void setGameWon(boolean gameWon) {
        this.gameWon = gameWon;
    }

    /**
     * @return the final score after gavem over
     */
    public int getFinalScore() {
        return score;
    }

    /**
     * @return the grid instance used for background visuals
     */
    public IGrid getGrid() {
        return grid;
    }

    /**
     * Returns the speed of the ball.
     *
     * @return the current ball speed
     */
    public int getBallSpeed() {
        return ballSpeed;
    }

    /**
     * @return the list of balls currently in play
     */
    public List<Ball> getBalls() {
        return balls;
    }

   
}