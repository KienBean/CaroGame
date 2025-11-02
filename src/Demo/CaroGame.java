package Demo;

import Controller.GameController;
import javax.swing.SwingUtilities;

public class CaroGame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new GameController();
            }
        });
    }
}