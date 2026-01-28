// 211466743 Tohar Yahakov Cohen.

package GeometricShapes;

import CollisionsRelated.CollisionInfo;
import CollisionsRelated.Velocity;
import Interfaces.HitListener;
import Interfaces.Sprite;
import Sprites.Block;
import WhileGameIsRun.Game;
import WhileGameIsRun.GameEnvironment;
import biuoop.DrawSurface;

import java.awt.Color;

/**
 * Represents a ball with a center point, radius, color, and velocity.
 */
public class Ball implements Sprite, HitListener {

    private Point center;
    private int r;
    private java.awt.Color color;
    private Velocity velocity;
    private GameEnvironment gameEnvironment;
    private int width;
    private int height;

    /**
     * Draws the ball on the given DrawSurface.
     * Interfaces.Sprite
     *
     * @param surface the DrawSurface on which to draw the ball.
     */
    public void drawOn(DrawSurface surface) {
        surface.setColor(this.color);
        surface.fillCircle(this.getX(), this.getY(), this.getSize());
    }

    /**
     * Updates the ball's state as time passes.
     */
    public void timePassed() {
        this.moveOneStep();
    }

    /**
     * Constructor for the Ball class.
     *
     * @param center          the center point of the ball.
     * @param r               the radius of the ball.
     * @param color           the color of the ball.
     * @param gameEnvironment the game environment of the ball.
     */
    public Ball(Point center, int r, java.awt.Color color, GameEnvironment gameEnvironment) {
        this.center = center;
        this.r = r;
        this.color = color;
        this.velocity = new Velocity(0, 0);
        this.gameEnvironment = gameEnvironment;
    }

    /**
     * Gets the X coordinate of the ball's center.
     *
     * @return the X coordinate.
     */
    public int getX() {
        return (int) this.center.getX();
    }

    /**
     * Gets the Y coordinate of the ball's center.
     *
     * @return the Y coordinate.
     */
    public int getY() {
        return (int) this.center.getY();
    }

    /**
     * Gets the size (radius) of the ball.
     *
     * @return the radius of the ball.
     */
    public int getSize() {
        return this.r;
    }

    /**
     * Sets the velocity of the ball.
     *
     * @param v the new velocity of the ball.
     */
    public void setVelocity(Velocity v) {
        this.velocity = v;
    }

    /**
     * Sets the velocity of the ball.
     *
     * @param dx the change in x direction.
     * @param dy the change in y direction.
     */
    public void setVelocity(double dx, double dy) {
        this.velocity = new Velocity(dx, dy);
    }

    /**
     * Sets a new center for the ball.
     *
     * @param center the new center point of the ball.
     */
    public void setCenter(Point center) {
        this.center = center;
    }

    /**
     * Gets the velocity of the ball.
     *
     * @return the velocity of the ball.
     */
    public Velocity getVelocity() {
        return this.velocity;
    }

    /**
     * Sets the boundaries within which the ball can move.
     *
     * @param width  the width of the boundary.
     * @param height the height of the boundary.
     */
    public void frameBoundries(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Moves the ball one step within the set boundaries.
     */
    public void moveOneStep() {
        Point nextCenter = this.getVelocity().applyToPoint(this.center);
        Line route = new Line(this.center, nextCenter);
        CollisionInfo info = this.gameEnvironment.getClosestCollision(route);

        if (info == null) {
            this.setCenter(nextCenter);
        } else {
            Velocity vel = info.collisionObject().hit(this, info.collisionPoint(), this.getVelocity());
            this.setVelocity(vel);
        }
    }

    /**
     * Adds the ball to the game.
     *
     * @param game the game to which the ball is added.
     */
    public void addToGame(Game game) {
        game.addSprite(this);
    }

    /**
     * Gets the center point of the ball.
     *
     * @return the center point of the ball.
     */
    public Point getCenter() {
        return this.center;
    }

    /**
     * Gets the color of the ball.
     *
     * @return the color of the ball.
     */
    public Color getColor() {
        return color;
    }

    /**
     * Sets the color of the ball.
     *
     * @param color the new color of the ball.
     */
    public void setColor(Color color) {
        this.color = color;
    }

    /**
     * Handles the hit event when the ball hits a block.
     *
     * @param beingHit the block being hit by the ball.
     * @param hitter   the ball hitting the block.
     */
    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        if (this == hitter) {
            this.setColor(beingHit.getColor());
        }
    }

    /**
     * Removes the ball from the game.
     *
     * @param g the game from which the ball is removed.
     */
    public void removeFromGame(Game g) {
        g.removeSprite(this);
    }
}
