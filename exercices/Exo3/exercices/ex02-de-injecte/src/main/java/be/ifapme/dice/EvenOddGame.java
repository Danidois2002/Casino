package be.ifapme.dice;

/**
 * "Pair ou impair ?": the player bets, the die is rolled.
 * Right guess: +2 €. Wrong guess: 0 €.
 *
 * INJECTION: the game does not create its die, it RECEIVES it in its
 * constructor. It only knows "a Die" (the interface): a real random die
 * in the program, a die that always shows 4 in a test...
 */
public class EvenOddGame {

    private final Die die;
    private int lastRoll;

    public EvenOddGame(Die die) {
        this.die = die;
    }

    /** Rolls the die and returns the gain in euros. */
    public int play(Parity guess) {
        lastRoll = die.roll();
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
