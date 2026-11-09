package be.ifapme.cashier;

/** Casino chips (see session 3). */
public enum Chip {
    WHITE("blanc", 1),
    RED("rouge", 5),
    GREEN("vert", 25),
    BLACK("noir", 100);

    private final String label;
    private final int value;

    Chip(String label, int value) {
        this.label = label;
        this.value = value;
    }

    public String getLabel() {
        return label;
    }

    public int getValue() {
        return value;
    }
}
