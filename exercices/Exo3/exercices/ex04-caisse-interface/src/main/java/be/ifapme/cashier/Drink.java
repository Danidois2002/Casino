package be.ifapme.cashier;

/** A drink from the casino bar. */
public class Drink implements Payable {

    private final String name;
    private final int price;

    public Drink(String name, int price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String getDescription() {
        return name;
    }

    @Override
    public int getPrice() {
        return price;
    }
}
