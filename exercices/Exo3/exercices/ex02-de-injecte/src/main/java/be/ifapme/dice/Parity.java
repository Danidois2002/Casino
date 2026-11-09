package be.ifapme.dice;

/** The player's bet: the die will be even or odd. */
public enum Parity {
    EVEN("pair"),
    ODD("impair");

    private final String label;

    Parity(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
