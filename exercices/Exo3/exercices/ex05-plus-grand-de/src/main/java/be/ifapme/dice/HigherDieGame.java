package be.ifapme.dice;

/**
 * "Plus grand ?" with a die:
 *   1. start(): the die is rolled and shown to the player;
 *   2. the player bets: the next roll will be LOWER, EQUAL or HIGHER;
 *   3. guess(...): the die is rolled again and the gain is returned:
 *        right LOWER or HIGHER guess: 5 €
 *        right EQUAL guess:          50 €
 *        wrong guess:                 0 €
 */
public class HigherDieGame {

    private final Die die;

    public HigherDieGame(Die die) {
        this.die = die;
    }

    /** Rolls the first die and returns its value. */
    public int start() {
        // TODO
        throw new UnsupportedOperationException("À implémenter : start");
    }

    /** Rolls the second die and returns the gain in euros. */
    public int guess(Guess guess) {
        // TODO
        throw new UnsupportedOperationException("À implémenter : guess");
    }

    /** The value of the last roll (the second die after guess()). */
    public int getLastRoll() {
        // TODO
        throw new UnsupportedOperationException("À implémenter : getLastRoll");
    }
}
