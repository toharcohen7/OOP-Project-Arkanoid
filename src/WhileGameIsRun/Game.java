// 211466743 Tohar Yahakov Cohen.

package WhileGameIsRun;

import java.util.ArrayList;
import java.util.List;
import java.awt.Color;

import GeometricShapes.Ball;
import GeometricShapes.Point;
import GeometricShapes.Rectangle;
import Interfaces.Collidable;
import Interfaces.HitListener;
import Interfaces.Sprite;
import Sprites.Block;
import Sprites.Paddle;
import Sprites.SpriteCollection;
import biuoop.GUI;
import biuoop.DrawSurface;
import biuoop.Sleeper;
import biuoop.KeyboardSensor;

/**
 * The Game class represents a game of Arkanoid, managing the sprites and collidables.
 */
public class Game implements HitListener {

    private SpriteCollection sprites;
    private GameEnvironment gameEnvi;
    private GUI screen;
    private List<Block> blocks;
    private List<Ball> balls;
    private List<Block> walls;
    private KeyboardSensor keyboardSensor;
    private Counter blocksCounter;
    private BlockRemover blockRemover;
    private Counter ballsCounter;
    private BallRemover ballRemover;
    private Counter score;
    private ScoreTrackingListener scoreTrackingListener;

    /**
     * Constructs a new Game object.
     */
    public Game() {
        this.sprites = new SpriteCollection();
        this.gameEnvi = new GameEnvironment();
        this.screen = new GUI("ARKANOID", 800, 600);
        this.blocks = new ArrayList<>();
        this.balls = new ArrayList<>();
        this.walls = new ArrayList<>();
        this.keyboardSensor = screen.getKeyboardSensor();
        this.blocksCounter = new Counter();
        this.blockRemover = new BlockRemover(this, blocksCounter);
        this.ballsCounter = new Counter();
        this.ballRemover = new BallRemover(this, ballsCounter);
        this.score = new Counter();
        this.scoreTrackingListener = new ScoreTrackingListener(this, this.score);
    }

    /**
     * Adds a collidable to the game environment.
     *
     * @param c the collidable to add.
     */
    public void addCollidable(Collidable c) {
        this.gameEnvi.addCollidable(c);
    }

    /**
     * Removes a collidable from the game environment.
     *
     * @param c the collidable to remove.
     */
    public void removeCollidable(Collidable c) {
        this.gameEnvi.removeCollidable(c);
    }

    /**
     * Adds a sprite to the game.
     *
     * @param s the sprite to add.
     */
    public void addSprite(Sprite s) {
        this.sprites.addSprite(s);
    }

    /**
     * Removes a sprite from the game.
     *
     * @param s the sprite to remove.
     */
    public void removeSprite(Sprite s) {
        this.sprites.removeSprite(s);
    }

    /**
     * Initializes a new game: creates the Blocks, Balls, Paddle, and adds them to the game.
     */
    public void initialize() {

        // Initialize balls.
        Ball ball = new Ball(new Point(250, 500), 5, Color.red, gameEnvi);
        ball.setVelocity(3, -3);
        ball.addToGame(this);
        balls.add(ball);
        ballsCounter.increase(1);

        // Initialize second ball.
        Ball ball2 = new Ball(new Point(550, 500), 5, Color.red, gameEnvi);
        ball2.setVelocity(-3, -3);
        ball2.addToGame(this);
        balls.add(ball2);
        ballsCounter.increase(1);

        // Initialize third ball.
        Ball ball3 = new Ball(new Point(550, 500), 5, Color.red, gameEnvi);
        ball3.setVelocity(-4, -3);
        ball3.addToGame(this);
        balls.add(ball3);
        ballsCounter.increase(1);

        // Initialize walls.
        Color wallsColor = new Color(170, 156, 129);
        Block a = new Block(new Rectangle(new Point(0, 20), 800, 20), wallsColor);
        Block b = new Block(new Rectangle(new Point(0, 40), 20, 560), wallsColor);
        Block c = new Block(new Rectangle(new Point(0, 600), 800, 0), Color.white);
        Block d = new Block(new Rectangle(new Point(780, 40), 20, 560), wallsColor);
        walls.add(a);
        walls.add(b);
        walls.add(c);
        walls.add(d);
        a.addToGame(this);
        b.addToGame(this);
        c.addToGame(this);
        d.addToGame(this);
        c.addHitListener(this.ballRemover);
        c.addHitListener(ball);
        c.addHitListener(ball2);
        c.addHitListener(ball3);

        // Initialize blocks.
        Color[] colors = new Color[]{new Color(42, 52, 25), new Color(189, 116, 42),
                new Color(196, 149, 109), new Color(124, 44, 9), new Color(233, 196, 92),
                new Color(244, 190, 162)};

        int placeY = 100;
        for (int i = 0; i < 6; i++) {
            int placeX = 720;
            for (int j = 11; j > i; j--) {
                Rectangle rec = new Rectangle(new Point(placeX, placeY), 60, 25);
                Block block = new Block(rec, colors[i]);
                this.blocks.add(block);
                block.addHitListener(this.blockRemover);
                blocksCounter.increase(1);
                block.addHitListener(ball);
                block.addHitListener(ball2);
                block.addHitListener(ball3);
                block.addHitListener(this.scoreTrackingListener);
                block.addToGame(this);
                placeX -= 60;
            }
            placeY += 25;
        }

        // Initialize paddle.
        Paddle paddle = new Paddle(new Rectangle(new Point(340, 555), 120, 25),
                screen.getDrawSurface().getWidth(), new Color(36, 3, 2),
                keyboardSensor, 5, this);
        paddle.addToGame(this);

        // Initialize score indicator.
        ScoreIndicator scoreIndicator = new ScoreIndicator(this.score);
        this.sprites.addSprite(scoreIndicator);
    }

    /**
     * Runs the game, starting the animation loop.
     */
    public void run() {
        Sleeper sleeper = new Sleeper();
        int framesPerSecond = 60;
        int millisecondsPerFrame = 1000 / framesPerSecond;
        while (true) {
            long startTime = System.currentTimeMillis(); // timing
            DrawSurface d = screen.getDrawSurface();
            this.sprites.drawAllOn(d);
            screen.show(d);
            this.sprites.notifyAllTimePassed();
            // timing
            long usedTime = System.currentTimeMillis() - startTime;
            long milliSecondLeftToSleep = millisecondsPerFrame - usedTime;
            if (milliSecondLeftToSleep > 0) {
                sleeper.sleepFor(milliSecondLeftToSleep);
            }
            if (blocksCounter.getValue() == 0) {
                score.increase(100);
                screen.close();
                return;
            }

            if (ballsCounter.getValue() == 0) {
                screen.close();
                return;
            }
        }
    }

    /**
     * Returns the list of balls in the game.
     *
     * @return the list of balls.
     */
    public List<Ball> getBalls() {
        return balls;
    }

    /**
     * Removes a ball from the game.
     *
     * @param ball the ball to remove.
     */
    public void removeBall(Ball ball) {
        this.balls.remove(ball);
    }

    /**
     * Removes a block from the game.
     *
     * @param block the block to remove.
     */
    public void removeBlock(Block block) {
        this.blocks.remove(block);
    }

    /**
     * Handles the hit event when a ball hits a block.
     *
     * @param beingHit the block that is being hit.
     * @param hitter   the ball that hit the block.
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        // No action needed for now.
    }
}
