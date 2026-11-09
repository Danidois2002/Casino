package be.ifapme.dice;

/** The player's bet on the second die, compared with the first one. */
public enum Guess {
    LOWER("plus petit"),
    EQUAL("égal"),
    HIGHER("plus grand");

    private final String label;

    Guess(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
