package be.ifapme.dice;

import java.util.Random;

/** A real die: a random value from 1 to 6. */
public class RandomDie implements Die {

    private final Random random = new Random();

    @Override
    public int roll() {
        return random.nextInt(6) + 1;
    }
}
