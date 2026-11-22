package be.ifapme.cashier;

public class Snack {

    private final String name;
    private final int price;

    public Snack(String name, int price) {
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