package no.uib.inf101.tbrickbreaker;

import javax.swing.JFrame;
import no.uib.inf101.tbrickbreaker.model.BrickBreakerModel;
import no.uib.inf101.tbrickbreaker.controller.BrickBreakerController;
import no.uib.inf101.tbrickbreaker.view.BrickBreakerView;

/**
 * Main entry point for the Brick Breaker game.
 * Sets up the model, view, controller, and starts the game window.
 */
public class Main {
    public static void main(String[] args) {
        int width = 800;
        int height = 600;

        BrickBreakerModel model = new BrickBreakerModel(width, height);
        BrickBreakerView view = new BrickBreakerView(model, width, height);
        BrickBreakerController controller = new BrickBreakerController(model, view);

        JFrame frame = new JFrame("Brick Breaker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.getContentPane().add(view);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }
}



