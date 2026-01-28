// 211466743 Tohar Yahakov Cohen.

package WhileGameIsRun;

import GeometricShapes.Ball;
import Interfaces.HitListener;
import Sprites.Block;

/**
 * The BlockRemover class is responsible for removing blocks from the game when they are hit by a ball.
 * It implements the HitListener interface.
 */
public class BlockRemover implements HitListener {

    private Game game;
    private Counter remainingBlocks;

    /**
     * Constructs a BlockRemover with the specified game and counter for remaining blocks.
     *
     * @param game            the game from which blocks will be removed.
     * @param remainingBlocks the counter that tracks the number of remaining blocks.
     */
    public BlockRemover(Game game, Counter remainingBlocks) {
        this.game = game;
        this.remainingBlocks = remainingBlocks;
    }

    /**
     * Handles the hit event when a block is hit by a ball.
     * Removes the block from the game, unregisters it from hit listeners, and decreases the remaining blocks counter.
     *
     * @param beingHit the block that was hit.
     * @param hitter   the ball that hit the block.
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        game.removeBlock(beingHit);
        beingHit.removeHitListener(this);
        beingHit.removeFromGame(this.game);
        this.remainingBlocks.decrease(1);
    }
}
