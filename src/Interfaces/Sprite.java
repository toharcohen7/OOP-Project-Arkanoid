// 211466743 Tohar Yahakov Cohen.

package Interfaces;

import biuoop.DrawSurface;

/**
 * The Interfaces.Sprite interface represents a game object that can be drawn on a DrawSurface
 * and updates its state over time.
 */
public interface Sprite {

    /**
     * Draws the sprite on the given DrawSurface.
     *
     * @param d the DrawSurface to draw on
     */
    void drawOn(DrawSurface d);

    /**
     * Notifies the sprite that a unit of time has passed.
     * This method is used to update the sprite's state.
     */
    void timePassed();

}
