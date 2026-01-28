// 211466743 Tohar Yahakov Cohen.

package WhileGameIsRun;

import CollisionsRelated.CollisionInfo;
import GeometricShapes.Line;
import GeometricShapes.Point;
import Interfaces.Collidable;

import java.util.ArrayList;

/**
 * The WhileGameIsRun.GameEnvironment class holds a collection of collidable objects and manages their interactions.
 */
public class GameEnvironment {

    private ArrayList<Collidable> collidables;

    /**
     * Constructor for the WhileGameIsRun.GameEnvironment class.
     */
    public GameEnvironment() {
        this.collidables = new ArrayList<>();
    }

    /**
     * Adds the given collidable to the environment.
     *
     * @param c the collidable to add.
     */
    public void addCollidable(Collidable c) {
        collidables.add(c);
    }

    /**
     * Removes a collidable object from the environment.
     *
     * @param c the collidable object to remove
     */
    public void removeCollidable(Collidable c) {
        collidables.remove(c);
    }

    /**
     * Returns the collidable at the specified index.
     *
     * @param index the index of the collidable to return.
     * @return the collidable at the specified index.
     */
    public Collidable getCollidable(int index) {
        return this.collidables.get(index);
    }

    /**
     * Returns the number of collidables in the environment.
     *
     * @return the number of collidables.
     */
    public int getNumOfCollidables() {
        return this.collidables.size();
    }

    /**
     * Returns the collision info of the nearest collision for the given trajectory.
     *
     * @param trajectory the line representing the trajectory.
     * @return the CollisionsRelated.CollisionInfo of the nearest collision, or null if no collision is detected.
     */
    public CollisionInfo getClosestCollision(Line trajectory) {
        if (!collidables.isEmpty()) {
            Point temp = null;
            Point closestPoint = null;
            int closestRecIndex = 0;
            double minimumDistance = Double.MAX_VALUE;

            for (int i = 0; i < collidables.size(); i++) {
                Collidable collidable = collidables.get(i);
                temp = trajectory.closestIntersectionToStartOfLine(collidable.getCollisionRectangle());
                if (temp == null) {
                    continue;
                }

                if (trajectory.start().distance(temp) < minimumDistance && trajectory.start().distance(temp) != 0) {
                    minimumDistance = trajectory.start().distance(temp);
                    closestPoint = temp;
                    closestRecIndex = i;
                }
            }

            if (closestPoint == null) {
                return null;
            }

            return new CollisionInfo(collidables.get(closestRecIndex), closestPoint);
        }

        return null;
    }
}
