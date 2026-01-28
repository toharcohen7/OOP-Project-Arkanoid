// 211466743 Tohar Yahakov Cohen.

package WhileGameIsRun;

import GeometricShapes.Ball;
import Interfaces.HitListener;
import Sprites.Block;

/**
 * The ScoreTrackingListener class tracks hits on blocks and updates the game's score accordingly.
 */
public class ScoreTrackingListener implements HitListener {

    private Game game;
    private Counter currentScore;

    /**
     * Constructs a ScoreTrackingListener with the given game and score counter.
     *
     * @param game         the game to track
     * @param scoreCounter the counter for tracking the score
     */
    public ScoreTrackingListener(Game game, Counter scoreCounter) {
        this.game = game;
        this.currentScore = scoreCounter;
    }

    /**
     * Updates the current score when a block is hit.
     *
     * @param beingHit the block being hit
     * @param hitter   the ball that hits the block
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        this.currentScore.increase(5);
    }
}
