// 211466743 Tohar Yahakov Cohen.

import WhileGameIsRun.Game;

/**
 * The Arkanoid class contains the main method to start the game.
 */
public class Arkanoid {

    /**
     * The main method to start the game.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        Game game = new Game();
        game.initialize();
        game.run();
    }
}

