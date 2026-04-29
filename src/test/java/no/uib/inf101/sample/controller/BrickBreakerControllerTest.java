package no.uib.inf101.sample.controller;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.event.KeyEvent;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import no.uib.inf101.tbrickbreaker.model.BrickBreakerModel;    
import no.uib.inf101.tbrickbreaker.controller.BrickBreakerController; 
import no.uib.inf101.tbrickbreaker.view.BrickBreakerView;

public class BrickBreakerControllerTest {

    private BrickBreakerModel model;
    private BrickBreakerView view;
    private BrickBreakerController controller;

    @BeforeEach
    public void setUp() {
        model = new BrickBreakerModel(800, 600);
        view = new BrickBreakerView(model, 800, 600);
        controller = new BrickBreakerController(model, view);
    }

    @Test
    public void testPaddleMovesLeft() {
        model.startGameFromStartScreen(); // Make sure the game is running
        int initialX = model.getPaddle().getShape().x;

        KeyEvent leftEvent = new KeyEvent(view, KeyEvent.KEY_PRESSED, System.currentTimeMillis(), 0, KeyEvent.VK_LEFT, '←');
        controller.keyPressed(leftEvent);

        int afterX = model.getPaddle().getShape().x;
        assertTrue(afterX < initialX, "Paddle should move left");
    }

    @Test
    public void testPaddleMovesRight() {
        model.startGameFromStartScreen();
        int initialX = model.getPaddle().getShape().x;

        KeyEvent rightEvent = new KeyEvent(view, KeyEvent.KEY_PRESSED, System.currentTimeMillis(), 0, KeyEvent.VK_RIGHT, '→');
        controller.keyPressed(rightEvent);

        int afterX = model.getPaddle().getShape().x;
        assertTrue(afterX > initialX, "Paddle should move right");
    }
}