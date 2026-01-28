// 211466743 Tohar Yahakov Cohen.

package Interfaces;

/**
 * Interface for objects that can notify listeners of hit events.
 */
public interface HitNotifier {
    /**
     * Adds hl as a listener to hit events.
     *
     * @param hl the hit listener to add.
     */
    void addHitListener(HitListener hl);

    /**
     * Removes hl from the list of listeners to hit events.
     *
     * @param hl the hit listener to remove.
     */
    void removeHitListener(HitListener hl);
}
