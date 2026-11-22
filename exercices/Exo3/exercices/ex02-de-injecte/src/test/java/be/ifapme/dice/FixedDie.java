package be.ifapme.dice;

/** A test die: always shows the same value. */
public class FixedDie implements Die {

    private final int value;

    public FixedDie(int value) {
        this.value = value;
    }

    @Override
    public int roll() {
        return value;
    }
}
