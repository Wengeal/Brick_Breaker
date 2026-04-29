package no.uib.inf101.sample.view;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


import no.uib.inf101.tbrickbreaker.model.BrickBreakerModel;
import no.uib.inf101.tbrickbreaker.view.BrickBreakerView;

public class BrickBreakerViewTest {

    private BrickBreakerModel model;
    private BrickBreakerView view;

    @BeforeEach
    public void setup() {
        model = new BrickBreakerModel(800, 600);
        view = new BrickBreakerView(model, 800, 600);
    }

    @Test
    public void testViewInitializesCorrectly() {
        assertNotNull(view);
        assertEquals(800, view.getPreferredSize().width);
        assertEquals(600, view.getPreferredSize().height);
    }

    @Test
    public void testRepaintDoesNotCrash() {
        assertDoesNotThrow(() -> view.repaint());
    }

    @Test
    public void testStartScreenAfterStartGame() {
        assertTrue(model.isStartScreen());
        model.startGameFromStartScreen();
        assertFalse(model.isStartScreen());
    }

    @Test
    public void testRenderingAfterGameOver() {
        model.startGameFromStartScreen();
        model.gameOver();
        assertTrue(model.isGameOver());
    }
}