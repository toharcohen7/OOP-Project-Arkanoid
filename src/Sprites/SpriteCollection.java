// 211466743 Tohar Yahakov Cohen.

package Sprites;

import java.util.ArrayList;

import Interfaces.Sprite;
import biuoop.DrawSurface;

/**
 * The Sprites.SpriteCollection class represents a collection of sprites in the game.
 * It manages adding sprites, updating their states, and drawing them on a DrawSurface.
 */
public class SpriteCollection {

    private ArrayList<Sprite> sprites;

    /**
     * Constructs a new Sprites.SpriteCollection with an empty list of sprites.
     */
    public SpriteCollection() {
        this.sprites = new ArrayList<>();
    }

    /**
     * Adds a sprite to the collection.
     *
     * @param s the sprite to add
     */
    public void addSprite(Sprite s) {
        this.sprites.add(s);
    }

    /**
     * Removes a sprite to the collection.
     *
     * @param s the sprite to remove
     */
    public void  removeSprite(Sprite s) {
        this.sprites.remove(s);
    }

    /**
     * Calls the timePassed() method on all sprites in the collection.
     * This method is typically called once per game frame to update sprite states.
     */
    public void notifyAllTimePassed() {
        for (int i = 0; i < sprites.size(); i++) {
            sprites.get(i).timePassed();
        }
    }

    /**
     * Calls the drawOn(d) method on all sprites in the collection.
     * This method is used to draw all sprites onto the given DrawSurface.
     *
     * @param d the DrawSurface to draw on
     */
    public void drawAllOn(DrawSurface d) {
        for (int i = 0; i < sprites.size(); i++) {
            sprites.get(i).drawOn(d);
        }
    }

}
