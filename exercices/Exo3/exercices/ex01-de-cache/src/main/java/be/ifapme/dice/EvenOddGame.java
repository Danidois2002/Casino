package be.ifapme.dice;

import java.util.Random;

/**
 * "Pair ou impair ?": the player bets, the die is rolled.
 * Right guess: +2 €. Wrong guess: 0 €.
 * A 6 on EVEN: +4 €.
 *
 * The die is created INSIDE the game (new Random()): nobody outside can
 * choose what it shows.
 */
public class EvenOddGame {

    private final Random random = new Random();
    private int lastRoll;

    /** Rolls the die and returns the gain in euros. */
    public int play(Parity guess) {
        lastRoll = random.nextInt(6) + 1; // 1 to 6
        boolean isEven = lastRoll % 2 == 0;
        if (guess == Parity.EVEN && lastRoll == 6) {
            return 4;
        }
        if (guess == Parity.EVEN && isEven) {
            return 2;
        }
        if (guess == Parity.ODD && !isEven) {
            return 2;
        }
        return 0;
    }

    /** What the die showed at the last play. */
    public int getLastRoll() {
        return lastRoll;
    }
}