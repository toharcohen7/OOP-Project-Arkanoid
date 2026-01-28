// 211466743 Tohar Yahakov Cohen.

package Interfaces;

import CollisionsRelated.Velocity;
import GeometricShapes.Ball;
import GeometricShapes.Point;
import GeometricShapes.Rectangle;

/**
 * The Interfaces.Collidable interface represents objects that can be collided with in the game.
 */
public interface Collidable {

    /**
     * Returns the "collision shape" of the object.
     *
     * @return the rectangle representing the collision shape of the object.
     */
    Rectangle getCollisionRectangle();

    /**
     * Notifies the object that a collision occurred at the specified point with the given velocity.
     *
     * @param collisionPoint  the point at which the collision occurred.
     * @param currentVelocity the current velocity of the object that hit.
     * @param hitter the ball whom collision accord with.
     * @return the new velocity expected after the hit.
     */
    Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity);
}
