// 211466743 Tohar Yahakov Cohen.

package CollisionsRelated;

import GeometricShapes.Point;

/**
 * CollisionsRelated.Velocity specifies the change in position on the `x` and the `y` axes.
 */
public class Velocity {

    private double dx;
    private double dy;

    /**
     * Constructs a velocity with the specified changes in the x and y directions.
     *
     * @param dx the change in x direction
     * @param dy the change in y direction
     */
    public Velocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * Applies this velocity to a given point, returning a new point with updated coordinates.
     *
     * @param p the original point
     * @return a new point after applying the velocity
     */
    public Point applyToPoint(Point p) {
        return new Point(p.getX() + dx, p.getY() + dy);
    }

    /**
     * Creates a new velocity from an angle and speed.
     *
     * @param angle the direction of the velocity in degrees
     * @param speed the magnitude of the velocity
     * @return a new CollisionsRelated.Velocity object based on the given angle and speed
     */
    public static Velocity fromAngleAndSpeed(double angle, double speed) {
        double dx = Math.sin(Math.toRadians(angle)) * speed;
        double dy = -Math.cos(Math.toRadians(angle)) * speed; // Negative because y-axis is inverted in graphics
        return new Velocity(dx, dy);
    }

    /**
     * Returns the change in x direction (dx) of this velocity.
     *
     * @return the change in x direction
     */
    public double getDX() {
        return this.dx;
    }

    /**
     * Returns the change in y direction (dy) of this velocity.
     *
     * @return the change in y direction
     */
    public double getDY() {
        return this.dy;
    }

    /**
     * Calculates the acceleration (magnitude of the velocity vector).
     *
     * @return the acceleration (magnitude of the velocity)
     */
    public double getAcceleration() {
        return Math.sqrt(dx * dx + dy * dy);
    }
}
