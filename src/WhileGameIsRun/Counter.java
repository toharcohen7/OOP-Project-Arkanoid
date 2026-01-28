// 211466743 Tohar Yahakov Cohen.

package WhileGameIsRun;

/**
 * The Counter class is a simple utility for tracking a count, which can be incremented or decremented.
 */
public class Counter {

    private int count;

    /**
     * Constructs a new Counter with an initial count of 0.
     */
    public Counter() {
        this.count = 0;
    }

    /**
     * Adds the specified number to the current count.
     *
     * @param number the number to add to the current count.
     */
    public void increase(int number) {
        this.count += number;
    }

    /**
     * Subtracts the specified number from the current count.
     *
     * @param number the number to subtract from the current count.
     */
    public void decrease(int number) {
        this.count -= number;
    }

    /**
     * Returns the current count.
     *
     * @return the current count.
     */
    public int getValue() {
        return this.count;
    }
}
