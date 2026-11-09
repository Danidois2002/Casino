package be.ifapme.cashier;

/** Casino chips. An enum cannot extend a class, but it CAN implement an interface. */
public enum Chip implements Payable {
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

    @Override
    public String getDescription() {
        return "Jeton " + label;
    }

    @Override
    public int getPrice() {
        return value;
    }
}
