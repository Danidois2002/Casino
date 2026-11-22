package be.ifapme.dice;

/** A test die: returns the given values, in order (new SequenceDie(3, 5) → 3, then 5). */
public class SequenceDie implements Die {

    private final int[] values;
    private int next = 0;

    public SequenceDie(int... values) {
        this.values = values;
    }

    @Override
    public int roll() {
        int value = values[next];
        next = next + 1;
        return value;
    }
}
