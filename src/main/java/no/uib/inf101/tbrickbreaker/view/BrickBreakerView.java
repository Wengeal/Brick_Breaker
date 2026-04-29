package no.uib.inf101.tbrickbreaker.view;

import javax.swing.JPanel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import no.uib.inf101.tbrickbreaker.model.Ball;
import no.uib.inf101.tbrickbreaker.model.Brick;
import no.uib.inf101.tbrickbreaker.model.BrickBreakerModel;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.IGrid;

/**
 * BrickBreakerView is responsible for rendering the entire game window.
 * The class displays the start screen, game status, and all game objects
 * based on information from the model.
 */

public class BrickBreakerView extends JPanel {

    private final BrickBreakerModel model;
    private final int width;
    private final int height;
    private final List<BackgroundParticle> backgroundParticles = new ArrayList<>();

    /**
     * Creates a new view for the BrickBreaker game.
     *
     * @param model  the model representing the game state
     * @param width  the width of the panel
     * @param height the height of the panel
     */

    public BrickBreakerView(BrickBreakerModel model, int width, int height) {
        this.model = model;
        this.width = width;
        this.height = height;
        setPreferredSize(new Dimension(width, height));
        setBackground(Color.BLACK);
        generateBackgroundParticles(100);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        moveBackgroundParticles();

        if (model.isStartScreen()) {
            drawStartScreen(g2);
            return;
        }

        if (model.isGameOver()) {
            drawGameOver(g2);
            return;
        }

        if (model.isGameWon()) {
            drawGameWon(g2);
            return;
        }

        if (!model.isStartScreen() && model.isPaused() && model.isGameRunning()) {
            drawPressPMessage(g2);
            return;
        }

        drawGrid(g2);
        drawBackgroundParticles(g2);
        drawGameElements(g2);
    }

    private void drawGrid(Graphics2D g2) {
        IGrid grid = model.getGrid();
        int panelWidth = getWidth();
        int panelHeight = getHeight();
        int rows = grid.getRows();
        int cols = grid.getCols();

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int x = (int) Math.round((double) col * panelWidth / cols);
                int y = (int) Math.round((double) row * panelHeight / rows);
                int nextX = (int) Math.round((double) (col + 1) * panelWidth / cols);
                int nextY = (int) Math.round((double) (row + 1) * panelHeight / rows);
                int cellWidth = nextX - x;
                int cellHeight = nextY - y;

                CellPosition pos = new CellPosition(row, col);
                Color cellColor = grid.getCellColor(pos);
                g2.setColor(cellColor);
                g2.fillRect(x, y, cellWidth, cellHeight);

                g2.setColor(Color.GRAY);
                g2.drawRect(x, y, cellWidth, cellHeight);
            }
        }
    }

    private void drawGameElements(Graphics2D g2) {
        List<Brick> bricks = model.getBricks();
        for (Brick brick : bricks) {
            g2.setColor(Color.WHITE);
            g2.fill(brick.getShape());
        }

        g2.setColor(Color.RED);
        g2.fill(model.getPaddle().getShape());

        g2.setColor(Color.BLACK);
        for (Ball ball : model.getBalls()) {
            g2.fill(ball.getShape());
        }

        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Serif", Font.BOLD, 20));
        String scoreText = "SCORE: " + model.getScore();
        int scoreTextWidth = g2.getFontMetrics().stringWidth(scoreText);
        g2.drawString(scoreText, getWidth() - scoreTextWidth - 20, 30);

        String levelText = "LEVEL: " + model.getLevel();
        int levelTextWidth = g2.getFontMetrics().stringWidth(levelText);
        g2.drawString(levelText, getWidth() - scoreTextWidth - levelTextWidth - 40, 30);
    }

    private void drawStartScreen(Graphics2D g2) {
        g2.setColor(Color.PINK);
        Font logoFont = new Font(Font.MONOSPACED, Font.BOLD, 36);
        g2.setFont(logoFont);
        String welcomeText = "WELCOME TO BRICK BREAKER GAME";
        int welcomeTextWidth = g2.getFontMetrics().stringWidth(welcomeText);
        int welcomeTextX = (getWidth() - welcomeTextWidth) / 2;
        int welcomeTextY = getHeight() / 2 - 30;
        g2.drawString(welcomeText, welcomeTextX, welcomeTextY);

        Font startFont = new Font(Font.MONOSPACED, Font.BOLD, 24);
        g2.setFont(startFont);
        String startText = "Press Space to Start";
        String pauseText = "Press P to Pause";
        int startTextWidth = g2.getFontMetrics().stringWidth(startText);
        int startTextX = (getWidth() - startTextWidth) / 2;
        int startTextY = getHeight() / 2 + 30;
        g2.drawString(startText, startTextX, startTextY);

        int pauseTextWidth = g2.getFontMetrics().stringWidth(pauseText);
        int pauseTextX = (getWidth() - pauseTextWidth) / 2;
        int pauseTextY = startTextY + 30;
        g2.drawString(pauseText, pauseTextX, pauseTextY);
    }

    private void drawPressPMessage(Graphics2D g2) {
        g2.setColor(new Color(0, 0, 0, 128));
        g2.fillRect(0, 0, getWidth(), getHeight());

        g2.setColor(Color.PINK);
        g2.setFont(new Font("Monospaced", Font.BOLD, 24));
        String pressPText = "Press 'P' to begin new round!";
        int textWidth = g2.getFontMetrics().stringWidth(pressPText);
        int x = (getWidth() - textWidth) / 2;
        int y = getHeight() / 2;
        g2.drawString(pressPText, x, y);
    }

    private void drawGameOver(Graphics2D g2) {
        g2.setColor(new Color(0, 0, 0, 128));
        g2.fillRect(0, 0, getWidth(), getHeight());

        g2.setColor(Color.PINK);
        g2.setFont(new Font("Monospaced", Font.BOLD, 36));
        String gameOverText = "GAME OVER";
        int textWidth = g2.getFontMetrics().stringWidth(gameOverText);
        int x = (getWidth() - textWidth) / 2;
        int y = getHeight() / 2;
        g2.drawString(gameOverText, x, y);

        g2.setFont(new Font("Monospaced", Font.PLAIN, 20));
        String finalScoreText = "Final Score: " + model.getFinalScore();
        int scoreWidth = g2.getFontMetrics().stringWidth(finalScoreText);
        int scoreX = (getWidth() - scoreWidth) / 2;
        int scoreY = y + 50;
        g2.drawString(finalScoreText, scoreX, scoreY);

        g2.setFont(new Font("Monospaced", Font.PLAIN, 16));
        String restartText = "Press 'R' to Restart";
        int restartWidth = g2.getFontMetrics().stringWidth(restartText);
        int restartX = (getWidth() - restartWidth) / 2;
        int restartY = scoreY + 30;
        g2.drawString(restartText, restartX, restartY);
    }

    private void drawGameWon(Graphics2D g2) {
        g2.setColor(Color.PINK);
        Font winFont = new Font("Monospaced", Font.BOLD, 36);
        g2.setFont(winFont);
        String winText = "YOU WIN!";
        int winTextWidth = g2.getFontMetrics().stringWidth(winText);
        int x = (getWidth() - winTextWidth) / 2;
        int y = getHeight() / 2;
        g2.drawString(winText, x, y);
    }

    private void drawBackgroundParticles(Graphics2D g2) {
        for (BackgroundParticle particle : backgroundParticles) {
            g2.setColor(particle.color);
            g2.fillOval(particle.x, particle.y, 3, 3);
        }
    }

    private void moveBackgroundParticles() {
        for (BackgroundParticle particle : backgroundParticles) {
            particle.move();
            if (particle.y > height) {
                particle.y = 0;
                particle.x = (int) (Math.random() * width);
            }
        }
    }

    private void generateBackgroundParticles(int count) {
        for (int i = 0; i < count; i++) {
            int x = (int) (Math.random() * width);
            int y = (int) (Math.random() * height);
            int speed = 1 + (int) (Math.random() * 2);
            Color color = Math.random() < 0.5 ? Color.WHITE : Color.ORANGE;
            backgroundParticles.add(new BackgroundParticle(x, y, speed, color));
        }
    }

    private static class BackgroundParticle {
        public int x, y;
        public int speed;
        public Color color;

        /**
         * Constructs a BackgroundParticle at a given position, speed, and color.
         *
         * @param x     the initial x-coordinate
         * @param y     the initial y-coordinate
         * @param speed the vertical speed of the particle
         * @param color the color of the particle
         */

        public BackgroundParticle(int x, int y, int speed, Color color) {
            this.x = x;
            this.y = y;
            this.speed = speed;
            this.color = color;
        }

        /**
         * Moves the particle vertical downward according to its speed
         */
        public void move() {
            y += speed;
        }
    }
}