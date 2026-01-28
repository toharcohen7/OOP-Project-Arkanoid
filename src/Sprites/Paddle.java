// 211466743 Tohar Yahakov Cohen.

package Sprites;

import java.awt.Color;

import CollisionsRelated.Velocity;
import GeometricShapes.Ball;
import GeometricShapes.Point;
import GeometricShapes.Rectangle;
import Interfaces.Collidable;
import Interfaces.Sprite;
import WhileGameIsRun.Game;
import biuoop.DrawSurface;
import GeometricShapes.Line;
import biuoop.KeyboardSensor;

/**
 * Represents a paddle in the game, which is a rectangle that can move left and right.
 */
public class Paddle implements Sprite, Collidable {

    private biuoop.KeyboardSensor keyboard;
    private Rectangle paddle;
    private Color color;
    private int speed;
    private int widthLim;
    private Game game;

    /**
     * Constructs a Paddle with the specified parameters.
     *
     * @param paddle   the rectangle representing the paddle.
     * @param widthLim the width limit of the paddle's movement.
     * @param color    the color of the paddle.
     * @param keyboard the keyboard sensor to detect key presses.
     * @param speed    the speed of the paddle's movement.
     * @param game     the game instance to which the paddle belongs.
     */
    public Paddle(Rectangle paddle, int widthLim, Color color, KeyboardSensor keyboard, int speed, Game game) {
        this.paddle = paddle;
        this.widthLim = widthLim;
        this.color = color;
        this.keyboard = keyboard;
        this.speed = speed;
        this.game = game;
    }

    /**
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        for (int i = 0; i < game.getBalls().size(); i++) {
            Rectangle nextPlace = new Rectangle(new Point(this.paddle.getUpperLeft().getX() - this.speed,
                    this.paddle.getUpperLeft().getY()), this.paddle.getWidth(), this.paddle.getHeight());
            if (nextPlace.contains(this.game.getBalls().get(i).getCenter())) {
                return;
            }
        }
        Point screenR = new Point(800, this.paddle.getUpperLeft().getY());
        Point screenL = new Point(0, this.paddle.getUpperLeft().getY());

        if (this.paddle.getRightEdge().isOnLine(screenL)) {
            Point n = new Point(screenR.getX() - paddle.getWidth(), this.paddle.getUpperLeft().getY());
            this.paddle = new Rectangle(n, this.paddle.getWidth(), this.paddle.getHeight());
        }
        if (keyboard.isPressed(KeyboardSensor.LEFT_KEY)) {
            Point l = new Point(this.paddle.getUpperLeft().getX() - speed, this.paddle.getUpperLeft().getY());
            this.paddle = new Rectangle(l, this.paddle.getWidth(), this.paddle.getHeight());
        }
    }

    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        for (int i = 0; i < game.getBalls().size(); i++) {
            Rectangle nextPlace = new Rectangle(new Point(this.paddle.getUpperLeft().getX() + this.speed,
                    this.paddle.getUpperLeft().getY()), this.paddle.getWidth(), this.paddle.getHeight());
            if (nextPlace.contains(this.game.getBalls().get(i).getCenter())) {
                return;
            }
        }

        Point screenR = new Point(800, this.paddle.getUpperLeft().getY());
        Point screenL = new Point(0, this.paddle.getUpperLeft().getY());

        if (this.paddle.getLeftEdge().isOnLine(screenR)) {
            Point n = new Point(screenL.getX() - paddle.getWidth(), screenL.getY());
            this.paddle = new Rectangle(n, this.paddle.getWidth(), this.paddle.getHeight());
        }

        if (keyboard.isPressed(KeyboardSensor.RIGHT_KEY)) {
            Point r = new Point(this.paddle.getUpperLeft().getX() + speed, this.paddle.getUpperLeft().getY());
            this.paddle = new Rectangle(r, this.paddle.getWidth(), this.paddle.getHeight());
        }
    }

    /**
     * Updates the paddle's state as time passes.
     */
    public void timePassed() {
        if (keyboard.isPressed(KeyboardSensor.LEFT_KEY)) {
            moveLeft();
        }
        if (keyboard.isPressed(KeyboardSensor.RIGHT_KEY)) {
            moveRight();
        }
    }

    /**
     * Draws the paddle on the given DrawSurface.
     *
     * @param d the DrawSurface to draw on.
     */
    public void drawOn(DrawSurface d) {
        d.setColor(Color.BLACK);
        d.drawRectangle((int) paddle.getUpperLeft().getX(), (int) paddle.getUpperLeft().getY(),
                (int) paddle.getWidth(), (int) paddle.getHeight());
        d.setColor(this.color);
        d.fillRectangle((int) paddle.getUpperLeft().getX(), (int) paddle.getUpperLeft().getY(),
                (int) paddle.getWidth(), (int) paddle.getHeight());
    }

    /**
     * Returns the collision rectangle of the paddle.
     *
     * @return the collision rectangle of the paddle.
     */
    public Rectangle getCollisionRectangle() {
        return this.paddle;
    }

    /**
     * Handles the hit event when the ball collides with the paddle.
     *
     * @param hitter           the ball that hit the paddle.
     * @param collisionPoint   the point at which the collision occurs.
     * @param currentVelocity  the current velocity of the ball.
     * @return the new velocity of the ball after the hit.
     */
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        if (paddle.getLeftEdge().isOnLine(collisionPoint)) {
            if (this.paddle.getUpperEdge().isOnLine(collisionPoint)) {
                return new Velocity(-1 * currentVelocity.getDX(), -1 * currentVelocity.getDY());
            }
            return new Velocity(-1 * currentVelocity.getDX(), currentVelocity.getDY());
        }

        if (paddle.getRightEdge().isOnLine(collisionPoint)) {
            if (this.paddle.getUpperEdge().isOnLine(collisionPoint)) {
                return new Velocity(currentVelocity.getDX(), -1 * currentVelocity.getDY());
            }
            return new Velocity(-1 * currentVelocity.getDX(), currentVelocity.getDY());
        }

        if (paddle.getUpperEdge().isOnLine(collisionPoint)) {
            int partSize = (int) (paddle.getWidth() / 5);
            Point a = new Point(this.paddle.getUpperEdge().start().getX() + partSize,
                    this.paddle.getUpperEdge().start().getY());
            Point b = new Point(this.paddle.getUpperEdge().start().getX() + 2 * partSize,
                    this.paddle.getUpperEdge().start().getY());
            Point c = new Point(this.paddle.getUpperEdge().start().getX() + 3 * partSize,
                    this.paddle.getUpperEdge().start().getY());
            Point d = new Point(this.paddle.getUpperEdge().start().getX() + 4 * partSize,
                    this.paddle.getUpperEdge().start().getY());

            Line line1 = new Line(this.paddle.getUpperEdge().start(), a);
            Line line2 = new Line(a, b);
            Line line3 = new Line(b, c);
            Line line4 = new Line(c, d);
            Line line5 = new Line(d, this.paddle.getUpperEdge().end());

            if (line1.isOnLine(collisionPoint)) {
                return Velocity.fromAngleAndSpeed(300, currentVelocity.getAcceleration());
            }
            if (line2.isOnLine(collisionPoint)) {
                return Velocity.fromAngleAndSpeed(330, currentVelocity.getAcceleration());
            }
            if (line3.isOnLine(collisionPoint)) {
                return new Velocity(currentVelocity.getDX(), -currentVelocity.getDY());
            }
            if (line4.isOnLine(collisionPoint)) {
                return Velocity.fromAngleAndSpeed(30, currentVelocity.getAcceleration());
            }
            if (line5.isOnLine(collisionPoint)) {
                return Velocity.fromAngleAndSpeed(60, currentVelocity.getAcceleration());
            }
        }
        return null;
    }

    /**
     * Adds this paddle to the game.
     *
     * @param g the game to which the paddle will be added.
     */
    public void addToGame(Game g) {
        g.addCollidable(this);
        g.addSprite(this);
    }
}
