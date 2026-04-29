package no.uib.inf101.sample.model;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import no.uib.inf101.tbrickbreaker.model.BrickBreakerModel; 
import no.uib.inf101.tbrickbreaker.model.Brick;

public class BrickBreakerModelTest {

    private BrickBreakerModel model;

    @BeforeEach
    public void setUp() {
        model = new BrickBreakerModel(800, 600);
    }

    @Test
    public void testMovePaddleLeft() {
        int initialX = model.getPaddle().getShape().x;
        model.movePaddleLeft();
        int newX = model.getPaddle().getShape().x;
        assertTrue(newX <= initialX); 
    }

    @Test
    public void testMovePaddleRight() {
        int initialX = model.getPaddle().getShape().x;
        model.movePaddleRight();
        int newX = model.getPaddle().getShape().x;
        assertTrue(newX >= initialX); 
    }

    @Test
    public void testPaddleBounds() {
        for (int i = 0; i < 100; i++) {
            model.movePaddleLeft();
        }
        int leftX = model.getPaddle().getShape().x;
        assertTrue(leftX >= 0); 

        for (int i = 0; i < 100; i++) {
            model.movePaddleRight();
        }
        int rightX = model.getPaddle().getShape().x + model.getPaddle().getShape().width;
        assertTrue(rightX <= 800); 
    }

    @Test
    public void testBrickInitialization() {
        List<Brick> bricks = model.getBricks();
        assertFalse(bricks.isEmpty(), "Bricks should be initialized");
    }

    @Test
    public void testLevelProgression() {
        assertEquals(1, model.getLevel());
        model.getBricks().clear();
        model.checkLevelCompletion();
        assertEquals(2, model.getLevel());
    }

    @Test
    public void testBrickRegenerationAfterLevelUp() {
        model.getBricks().clear();
        model.checkLevelCompletion();
        assertFalse(model.getBricks().isEmpty(), "Bricks should be regenerated after level up");
    }

    @Test
    public void testBallSpeedIncreasesWithLevel() {
        int initialSpeed = model.getBallSpeed();
        model.goToNextLevel();
        int newSpeed = model.getBallSpeed();
        assertTrue(newSpeed > initialSpeed);
    }

    @Test
    public void testGameStopsAfterThreeLevels() {
        model.getBricks().clear();
        for (int i = 0; i < 3; i++) {
            model.checkLevelCompletion();
            model.getBricks().clear();
            model.goToNextLevel();
        }
        assertFalse(model.isGameRunning());
    }

    @Test
    public void testGameOverFlag() {
        model.startGameFromStartScreen(); 
        model.gameOver();
        assertTrue(model.isGameOver());
    }

    @Test
    public void testRestartGameResetsState() {
        model.goToNextLevel();
        model.restartGame();
        assertEquals(1, model.getLevel());
        assertTrue(model.isGameRunning());
    }
}
