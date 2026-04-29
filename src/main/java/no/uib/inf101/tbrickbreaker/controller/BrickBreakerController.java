package no.uib.inf101.tbrickbreaker.controller;


import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import no.uib.inf101.tbrickbreaker.model.BrickBreakerModel;
import no.uib.inf101.tbrickbreaker.view.BrickBreakerView;

/**
 * Controller class for the Brick Breaker game.
 * This class handles keyboard input and connects
 * it to corresponding actions in the game, such as
 * moving the paddle, starting, pausing, or restarting the game.
 */
public class BrickBreakerController implements KeyListener {
    private final BrickBreakerModel model;
    private final BrickBreakerView view;

    /**
     * Constructs a BrickBreakerController.
     *
     * @param model The model object containing the game data.
     * @param view  The view object that displays the game on screen.
     */
    public BrickBreakerController(BrickBreakerModel model, BrickBreakerView view) {
        this.model = model;
        this.view = view;

        view.addKeyListener(this);
        view.setFocusable(true);

        startGameLoop();
    }

    private void startGameLoop() {
        new Thread(() -> {
            while (true) {
                if (model.isGameRunning() && !model.isPaused()) {
                        model.moveBall();
                        model.checkLevelCompletion();
                    
                }
                view.repaint();

                try {
                    Thread.sleep(10); 
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }).start();
    }

    @Override
    public void keyTyped(KeyEvent e) {
    
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        if (model.isStartScreen()) {
            if (keyCode == KeyEvent.VK_SPACE) {
                model.startGameFromStartScreen();
            }
        } else {
            switch (keyCode) {
                case KeyEvent.VK_LEFT:
                    model.movePaddleLeft();
                    break;
                case KeyEvent.VK_RIGHT:
                    model.movePaddleRight();
                    break;
                case KeyEvent.VK_P:
                    model.togglePause();
                    break;
                case KeyEvent.VK_R:
                    model.restartGame();
                    break;
                default:
                    break;
            }
        }
        view.repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }

    
}

