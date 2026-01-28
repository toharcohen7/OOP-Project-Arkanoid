// 211466743 Tohar Yahakov Cohen.

package WhileGameIsRun;

import GeometricShapes.Ball;
import Interfaces.HitListener;
import Sprites.Block;

/**
 * The BallRemover class is responsible for removing balls from the game when they hit a specific block.
 * It implements the HitListener interface.
 */
public class BallRemover implements HitListener {

    private Game game;
    private Counter remainingBalls;

    /**
     * Constructs a BallRemover with the specified game and counter for remaining balls.
     *
     * @param game          the game from which balls will be removed.
     * @param remainingBalls the counter that tracks the number of remaining balls.
     */
    public BallRemover(Game game, Counter remainingBalls) {
        this.game = game;
        this.remainingBalls = remainingBalls;
    }

    /**
     * Handles the hit event when a ball hits a block.
     * Removes the ball from the game and decreases the remaining balls counter.
     *
     * @param beingHit the block that was hit.
     * @param hitter   the ball that hit the block.
     */
    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        game.removeBall(hitter);
        hitter.removeFromGame(this.game);
        this.remainingBalls.decrease(1);
    }
}
