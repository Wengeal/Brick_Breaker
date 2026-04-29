package no.uib.inf101.tbrickbreaker.controller;

/**
 * An interface that defines the functionality of a Brick Breaker model.
 * This allows the controller to interact with various implementations
 * of the game model and makes testing easier by enabling isolation.
 */
public interface ControllableBrickModel {

    /**
     * Checks if the game is currently on the start screen.
     *
     * @return true if the start screen is active, false otherwise
     */
    boolean isStartScreen();
  
    /**
     * Starts the game from the start screen, typically after
     * the player presses a specific key (e.g., spacebar).
     */
    void startGameFromStartScreen();
  
    /**
     * Moves the paddle one step to the left.
     */
    void movePaddleLeft();
  
    /**
     * Moves the paddle one step to the right.
     */
    void movePaddleRight();
  
    /**
     * Toggles the paused state of the game.
     * Called when the player presses e.g. the 'P' key.
     */
    void togglePause();
  
    /**
     * Checks if the game is currently paused.
     *
     * @return true if the game is paused, false otherwise
     */
    boolean isPaused();
  
    /**
     * Restarts the game, resetting score and level.
     */
    void restartGame();
  }
