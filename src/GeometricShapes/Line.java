// 211466743 Tohar Yahakov Cohen.

package GeometricShapes;

import java.util.ArrayList;

/**
 * Represents a line segment in a 2D plane defined by two points.
 */
public class Line {

    private Point start;
    private Point end;
    static final double EPSILON = 0.000000000001;

    /**
     * Constructs a line given two points.
     *
     * @param start the starting point of the line
     * @param end   the ending point of the line
     */
    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    /**
     * Constructs a line given the coordinates of two points.
     *
     * @param x1 the x-coordinate of the starting point
     * @param y1 the y-coordinate of the starting point
     * @param x2 the x-coordinate of the ending point
     * @param y2 the y-coordinate of the ending point
     */
    public Line(double x1, double y1, double x2, double y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    /**
     * Returns the length of the line.
     *
     * @return the length of the line
     */
    public double length() {
        return this.start.distance(end);
    }

    /**
     * Returns the middle point of the line.
     *
     * @return the middle point of the line
     */
    public Point middle() {
        return new Point((this.start.getX() + this.end.getX()) / 2, (this.start.getY() + this.end.getY()) / 2);
    }

    /**
     * Returns the starting point of the line.
     *
     * @return the starting point of the line
     */
    public Point start() {
        return this.start;
    }

    /**
     * Returns the ending point of the line.
     *
     * @return the ending point of the line
     */
    public Point end() {
        return this.end;
    }

    /**
     * Determines if this line intersects with another line.
     *
     * @param other the other line
     * @return true if the lines intersect, false otherwise
     */
    public boolean isIntersecting(Line other) {

        // Checking if they are the same line.
        if (this.equals(other)) {
            return true;
        }

        // Checking if they have more than one intersection point.
        if (this.isOnLine(other.start) || this.isOnLine(other.end)
                || other.isOnLine(this.start) || other.isOnLine(this.end)) {
            return true;
        }

        return this.intersectionWith(other) != null;
    }

    /**
     * Determines if two lines intersect.
     *
     * @param other1 the first other line
     * @param other2 the second other line
     * @return true if the lines intersect, false otherwise
     */
    public boolean isIntersecting(Line other1, Line other2) {

        // Checking if they are the same line.
        if (other1.equals(other2)) {
            return true;
        }

        // Checking if they have more than one intersection point.
        if (other2.isOnLine(other1.start) || other2.isOnLine(other1.end)
                || other1.isOnLine(other2.start) || other1.isOnLine(other2.end)) {
            return true;
        }

        return other1.intersectionWith(other2) != null;
    }

    /**
     * Returns the intersection point with another line, if it exists.
     *
     * @param other the other line
     * @return the intersection point, or null if there is no intersection
     */
    public Point intersectionWith(Line other) {

        // Checking if they are the same line.
        if (this.equals(other)) {
            return null;
        }

        // Checking if both lines have the same slope.
        if (isCompare(this.mCline(), other.mCline())) {

            // If they are parallel.
            if (!isCompare(this.bCon(), other.bCon())) {
                return null;
            }

            // Checking if they aren't touching
            if (!this.isOnLine(other.start) && !this.isOnLine(other.end)
                    && !other.isOnLine(this.start()) && !other.isOnLine(this.end)) {
                return null;
            }

            if (isCompare(this.start.getX(), other.end.getX()) && isCompare(this.start.getY(), other.end.getY())) {
                return this.start;
            }
            if (isCompare(this.end.getX(), other.start.getX()) && isCompare(this.end.getY(), other.start.getY())) {
                return this.end;
            }
            return null;
        }

        // Checking if 'this' line is vertical.
        if (this.mCline() == Double.POSITIVE_INFINITY || this.mCline() == Double.NEGATIVE_INFINITY) {
            Point a = new Point(this.start.getX(), (other.mCline() * this.start.getX()) + other.bCon());
            if (this.isOnLine(a) && other.isOnLine(a)) {
                return a;
            }
            return null;
        }

        // Checking if 'other' line is vertical.
        if (other.mCline() == Double.POSITIVE_INFINITY || other.mCline() == Double.NEGATIVE_INFINITY) {
            Point b = new Point(other.start.getX(), (this.mCline() * other.start.getX()) + this.bCon());
            if (this.isOnLine(b) && other.isOnLine(b)) {
                return b;
            }
            return null;
        }

        // Finding intersection point between two 'regular' lines.
        double x = (other.bCon() - this.bCon()) / (this.mCline() - other.mCline());
        Point p1 = new Point(x, (this.mCline() * x) + this.bCon());
        if (this.isOnLine(p1) && other.isOnLine(p1)) {
            return p1;
        }
        return null;
    }

    /**
     * Compares this line with another line for equality.
     *
     * @param other the other line
     * @return true if the lines are equal, false otherwise
     */
    public boolean equals(Line other) {
        return (isCompare(this.start.getX(), other.start.getX()) && isCompare(this.start.getY(), other.start.getY())
                && isCompare(this.end.getX(), other.end.getX()) && isCompare(this.end.getY(), other.end.getY()))
                || (isCompare(this.start.getX(), other.end.getX()) && isCompare(this.start.getY(), other.end.getY())
                && isCompare(this.end.getX(), other.start.getX()) && isCompare(this.end.getY(), other.start.getY()));
    }


    /**
     * Returns the closest intersection point to the start of the line, if there is no intersection returns null.
     *
     * @param rect the rectangle with which intersection points are calculated
     * @return the closest intersection point to the start of the line, or null if no intersection exists
     */
    public Point closestIntersectionToStartOfLine(Rectangle rect) {

        java.util.List<Point> points = new ArrayList<>();
        points = rect.intersectionPoints(this);
        if (points.isEmpty()) {
            return null;
        }
        if (points.size() == 1) {
            return points.get(0);
        }
        Point closest = points.get(0);
        for (int i = 0; i < points.size(); i++) {
            if (points.get(i).distance(this.start) < closest.distance(this.start)) {
                closest = points.get(i);
            }
        }
        return closest;
    }

    /**
     * Checks if a point is on this line.
     *
     * @param a the point to check
     * @return true if the point is on the line, false otherwise
     */
    public boolean isOnLine(Point a) {

        // If vertical checking
        if (this.mCline() == Double.NEGATIVE_INFINITY) {
            if (isCompare(a.getX(), this.start.getX())) {
                return a.getY() <= this.start.getY() && a.getY() >= this.end.getY();
            }
            return false;
        }
        if (this.mCline() == Double.POSITIVE_INFINITY) {
            if (isCompare(a.getX(), this.start.getX())) {
                return a.getY() >= this.start.getY() && a.getY() <= this.end.getY();
            }
            return false;
        }

        // if not vertical
        if (isCompare(a.getY(), (this.mCline() * a.getX()) + this.bCon())) {
            return a.getX() >= Math.min(this.start.getX(), this.end.getX())
                    && a.getX() <= Math.max(this.start.getX(), this.end.getX())
                    && a.getY() >= Math.min(this.start.getY(), this.end.getY())
                    && a.getY() <= Math.max(this.start.getY(), this.end.getY());
        }
        return false;
    }

    /**
     * Finds the slope of the line.
     *
     * @return the slope of the line
     */
    private double mCline() {
        if (isCompare(this.start.getX(), this.end.getX())) {
            if (this.start.getY() > this.end.getY()) {
                return Double.NEGATIVE_INFINITY;
            }
            return Double.POSITIVE_INFINITY;
        }

        return (this.start.getY() - this.end.getY()) / (this.start.getX() - this.end.getX());
    }

    /**
     * Finds the constant b in the line formula.
     *
     * @return the constant b in the line formula
     */
    private double bCon() {
        if (this.mCline() == Double.POSITIVE_INFINITY || this.mCline() == Double.NEGATIVE_INFINITY) {
            return this.start.getX();
        }
        return (this.start.getY() - (mCline() * this.start.getX()));
    }

    /**
     * Checks if the difference between two numbers is equal to zero within a small
     * tolerance.
     *
     * @param x the first number
     * @param y the second number
     * @return true if the difference is less than epsilon, false otherwise
     */
    private boolean isCompare(double x, double y) {
        return Math.abs(y - x) < EPSILON;
    }

}
