// 211466743 Tohar Yahakov Cohen.

package WhileGameIsRun;

import Interfaces.Sprite;
import biuoop.DrawSurface;

import java.awt.Color;

/**
 * The ScoreIndicator class implements a sprite that displays the current score on the screen.
 */
public class ScoreIndicator implements Sprite {

    private Counter counter;

    /**
     * Constructs a ScoreIndicator with the given Counter.
     *
     * @param counter the Counter to display
     */
    public ScoreIndicator(Counter counter) {
        this.counter = counter;
    }

    /**
     * Draws the score indicator on the given DrawSurface.
     *
     * @param d the DrawSurface to draw on
     */
    public void drawOn(DrawSurface d) {
        d.setColor(Color.WHITE);
        d.drawRectangle(0, 0, 800, 20);
        d.fillRectangle(0, 0, 800, 20);
        d.setColor(Color.BLACK);
        d.drawText(340, 19, "Score: " + counter.getValue(), 18);
    }

    /**
     * Notifies the sprite that time has passed.
     * Currently, no action is needed for the ScoreIndicator.
     */
    public void timePassed() {
        // No action needed for now.
    }

}
