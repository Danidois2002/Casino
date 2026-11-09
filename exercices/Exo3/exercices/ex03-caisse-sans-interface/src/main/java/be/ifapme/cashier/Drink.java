package be.ifapme.cashier;

/** A drink from the casino bar. */
public class Drink {

    private final String name;
    private final int price;

    public Drink(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }
}
