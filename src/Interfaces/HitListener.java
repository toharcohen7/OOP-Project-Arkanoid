// 211466743 Tohar Yahakov Cohen.

package Interfaces;

import GeometricShapes.Ball;
import Sprites.Block;

/**
 * Interface for objects that want to be notified of hit events.
 */
public interface HitListener {

    /**
     * This method is called whenever the beingHit object is hit.
     *
     * @param beingHit the block that is being hit.
     * @param hitter the ball that is doing the hitting.
     */
    void hitEvent(Block beingHit, Ball hitter);
}
