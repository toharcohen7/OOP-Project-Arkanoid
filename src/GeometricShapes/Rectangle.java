// 211466743 Tohar Yahakov Cohen.

package GeometricShapes;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/**
 * Represents a rectangle, defined by an upper-left corner, width, and height.
 */
public class Rectangle {

    private double width;
    private double height;
    private Point upperLeft;

    /**
     * Constructs a rectangle with a specified upper-left corner, width, and height.
     *
     * @param upperLeft the upper-left corner of the rectangle
     * @param width     the width of the rectangle
     * @param height    the height of the rectangle
     */
    public Rectangle(Point upperLeft, double width, double height) {
        this.upperLeft = upperLeft;
        this.width = width;
        this.height = height;
    }

    /**
     * Returns the width of the rectangle.
     *
     * @return the width of the rectangle
     */
    public double getWidth() {
        return this.width;
    }

    /**
     * Returns the height of the rectangle.
     *
     * @return the height of the rectangle
     */
    public double getHeight() {
        return this.height;
    }

    /**
     * Returns the upper-left corner of the rectangle.
     *
     * @return the upper-left corner of the rectangle
     */
    public Point getUpperLeft() {
        return this.upperLeft;
    }

    /**
     * Returns a list of intersection points between this rectangle and a given line.
     *
     * @param line the line to intersect with the rectangle
     * @return a list of intersection points, or an empty list if there are none
     */
    public java.util.List<Point> intersectionPoints(Line line) {
        Set<Point> intersectionSet = new HashSet<>();

        Point upperIntersection = this.getUpperEdge().intersectionWith(line);
        if (upperIntersection != null) {
            intersectionSet.add(upperIntersection);
        }

        Point bottomIntersection = this.getBottomEdge().intersectionWith(line);
        if (bottomIntersection != null) {
            intersectionSet.add(bottomIntersection);
        }

        Point leftIntersection = this.getLeftEdge().intersectionWith(line);
        if (leftIntersection != null) {
            intersectionSet.add(leftIntersection);
        }

        Point rightIntersection = this.getRightEdge().intersectionWith(line);
        if (rightIntersection != null) {
            intersectionSet.add(rightIntersection);
        }

        return new ArrayList<>(intersectionSet);
    }

    /**
     * Returns the upper edge of this rectangle.
     *
     * @return the upper edge of this rectangle
     */
    public Line getUpperEdge() {
        return new Line(this.upperLeft, new Point(this.upperLeft.getX() + this.width, this.upperLeft.getY()));
    }

    /**
     * Returns the bottom edge of this rectangle.
     *
     * @return the bottom edge of this rectangle
     */
    public Line getBottomEdge() {
        return new Line(new Point(this.upperLeft.getX(), this.upperLeft.getY() + this.height),
                new Point(this.upperLeft.getX() + this.width, this.upperLeft.getY() + this.height));
    }

    /**
     * Returns the left edge of this rectangle.
     *
     * @return the left edge of this rectangle
     */
    public Line getLeftEdge() {
        return new Line(this.upperLeft, new Point(this.upperLeft.getX(), this.upperLeft.getY() + this.height));
    }

    /**
     * Returns the right edge of this rectangle.
     *
     * @return the right edge of this rectangle
     */
    public Line getRightEdge() {
        return new Line(new Point(this.upperLeft.getX() + this.width, this.upperLeft.getY()),
                new Point(this.upperLeft.getX() + this.width, this.upperLeft.getY() + this.height));
    }

    /**
     * Checks if a given point is inside this rectangle.
     *
     * @param point the point to check
     * @return true if the point is inside the rectangle, false otherwise
     */
    public boolean contains(Point point) {
        return point.getY() >= this.upperLeft.getY() && point.getY() <= (this.upperLeft.getY() + this.height)
                && point.getX() >= this.upperLeft.getX() && point.getX() <= (this.upperLeft.getX() + this.width);
    }
}
