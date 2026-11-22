package be.ifapme.cashier;

/** A snack from the casino bar. */
public class Snack implements Payable {

    private final String name;
    private final int price;

    public Snack(String name, int price) {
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