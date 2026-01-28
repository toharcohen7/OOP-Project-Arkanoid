// 211466743 Tohar Yahakov Cohen.

package Sprites;

import CollisionsRelated.Velocity;
import GeometricShapes.Ball;
import GeometricShapes.Point;
import GeometricShapes.Rectangle;
import Interfaces.Collidable;
import Interfaces.HitListener;
import Interfaces.HitNotifier;
import Interfaces.Sprite;
import WhileGameIsRun.Game;
import biuoop.DrawSurface;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a block that can be drawn on the screen and can collide with other objects.
 */
public class Block implements Collidable, Sprite, HitNotifier {

    private Rectangle rec;
    private Color color;
    private List<HitListener> events = new ArrayList<>();

    /**
     * Draws the block on the given DrawSurface.
     *
     * @param surface the DrawSurface on which to draw the block.
     */
    public void drawOn(DrawSurface surface) {
        surface.setColor(Color.BLACK);
        surface.drawRectangle((int) this.getUpperLeft().getX(), (int) this.getUpperLeft().getY(),
                (int) this.getWidth(), (int) this.getHeight());
        surface.setColor(color);
        surface.fillRectangle((int) this.getUpperLeft().getX(), (int) this.getUpperLeft().getY(),
                (int) this.getWidth(), (int) this.getHeight());
    }

    /**
     * Notifies the block that time has passed. Currently, does nothing.
     */
    @Override
    public void timePassed() {
        // No action needed for now
    }

    /**
     * Gets the collision rectangle of the block.
     *
     * @return the collision rectangle.
     */
    public Rectangle getCollisionRectangle() {
        return new Rectangle(this.getUpperLeft(), this.getWidth(), this.getHeight());
    }

    /**
     * Handles the event of a collision with the block.
     *
     * @param collisionPoint  the point where the collision occurred.
     * @param currentVelocity the current velocity of the object colliding with the block.
     * @param hitter          the ball that collided with the block.
     * @return the new velocity after the collision.
     */
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        Rectangle collisionRec = this.getCollisionRectangle();

        if (!ballColorMatch(hitter)) {
            this.notifyHit(hitter);
        } else {
            hitter.setColor(this.color);
        }

        // Upper edge.
        if (collisionRec.getUpperEdge().isOnLine(collisionPoint)) {
            // Left Upper corner.
            if (collisionRec.getLeftEdge().isOnLine(collisionPoint)) {
                return new Velocity(-1 * currentVelocity.getDX(), -1 * currentVelocity.getDY());
            }
            // Right Upper corner.
            if (collisionRec.getRightEdge().isOnLine(collisionPoint)) {
                return new Velocity(currentVelocity.getDX(), -1 * currentVelocity.getDY());
            }

            return new Velocity(currentVelocity.getDX(), -1 * currentVelocity.getDY());
        }

        // Bottom edge.
        if (collisionRec.getBottomEdge().isOnLine(collisionPoint)) {
            // Left Bottom corner.
            if (collisionRec.getLeftEdge().isOnLine(collisionPoint)) {
                return new Velocity(currentVelocity.getDX(), -1 * currentVelocity.getDY());
            }
            // Right Bottom corner.
            if (collisionRec.getRightEdge().isOnLine(collisionPoint)) {
                return new Velocity(currentVelocity.getDX(), -1 * currentVelocity.getDY());
            }

            return new Velocity(currentVelocity.getDX(), -1 * currentVelocity.getDY());
        }

        // Left wall.
        if (collisionRec.getLeftEdge().isOnLine(collisionPoint)) {
            return new Velocity(-1 * currentVelocity.getDX(), currentVelocity.getDY());
        }

        // Right wall.
        if (collisionRec.getRightEdge().isOnLine(collisionPoint)) {
            return new Velocity(-1 * currentVelocity.getDX(), currentVelocity.getDY());
        }

        return null;
    }

    /**
     * Creates a new block with the specified rectangle and color.
     *
     * @param rec   the rectangle defining the block's dimensions and location.
     * @param color the color of the block.
     */
    public Block(Rectangle rec, Color color) {
        this.rec = rec;
        this.color = color;
    }

    /**
     * Creates a new block with the specified rectangle and sets the color to black.
     *
     * @param rec the rectangle defining the block's dimensions and location.
     */
    public Block(Rectangle rec) {
        this.rec = rec;
        this.color = new Color(0, 0, 0);
    }

    /**
     * Returns the width of the block.
     *
     * @return the width of the block.
     */
    public double getWidth() {
        return rec.getWidth();
    }

    /**
     * Returns the height of the block.
     *
     * @return the height of the block.
     */
    public double getHeight() {
        return rec.getHeight();
    }

    /**
     * Returns the upper-left point of the block.
     *
     * @return the upper-left point of the block.
     */
    public Point getUpperLeft() {
        return rec.getUpperLeft();
    }

    /**
     * Returns the color of the block.
     *
     * @return the color of the block.
     */
    public Color getColor() {
        return color;
    }

    /**
     * Adds the block to the game.
     *
     * @param game the game to which the block is added.
     */
    public void addToGame(Game game) {
        game.addSprite(this);
        game.addCollidable(this);
    }

    /**
     * Removes the block from the game.
     *
     * @param game the game from which the block is removed.
     */
    public void removeFromGame(Game game) {
        game.removeCollidable(this);
        game.removeSprite(this);
    }

    /**
     * Checks if the ball's color matches the block's color.
     *
     * @param ball the ball whose color is being checked.
     * @return true if the colors match, false otherwise.
     */
    public boolean ballColorMatch(Ball ball) {
        return this.color.equals(ball.getColor());
    }

    /**
     * Adds a hit listener to the block.
     *
     * @param hl the hit listener to add.
     */
    @Override
    public void addHitListener(HitListener hl) {
        this.events.add(hl);
    }

    /**
     * Removes a hit listener from the block.
     *
     * @param hl the hit listener to remove.
     */
    @Override
    public void removeHitListener(HitListener hl) {
        this.events.remove(hl);
    }

    /**
     * Notifies all registered hit listeners about a hit event.
     *
     * @param hitter the ball that hit the block.
     */
    private void notifyHit(Ball hitter) {
        // Make a copy of the hitListeners before iterating over them.
        List<HitListener> listeners = new ArrayList<>(this.events);
        // Notify all listeners about a hit event:
        for (HitListener hl : listeners) {
            hl.hitEvent(this, hitter);
        }
    }
}
