// 211466743 Tohar Yahakov Cohen.

package CollisionsRelated;

import GeometricShapes.Point;
import Interfaces.Collidable;

/**
 * The CollisionsRelated.CollisionInfo class holds information about a collision that occurred.
 */
public class CollisionInfo {

    private Collidable collisionRec;
    private Point collisionPoint;

    /**
     * Creates a new CollisionsRelated.CollisionInfo object with the specified collidable and collision point.
     *
     * @param collisionRec   the collidable object involved in the collision.
     * @param collisionPoint the point at which the collision occurs.
     */
    public CollisionInfo(Collidable collisionRec, Point collisionPoint) {
        this.collisionRec = collisionRec;
        this.collisionPoint = collisionPoint;
    }

    /**
     * Returns the point at which the collision occurs.
     *
     * @return the collision point.
     */
    public Point collisionPoint() {
        return collisionPoint;
    }

    /**
     * Returns the collidable object involved in the collision.
     *
     * @return the collidable object.
     */
    public Collidable collisionObject() {
        return collisionRec;
    }
}
