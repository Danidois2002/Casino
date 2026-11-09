package be.ifapme.cashier;

/** A ticket for a casino event (poker evening, show...). */
public class Ticket implements Payable {

    private final String event;
    private final int cost;

    public Ticket(String event, int cost) {
        this.event = event;
        this.cost = cost;
    }

    @Override
    public String getDescription() {
        return event;
    }

    @Override
    public int getPrice() {
        return cost;
    }
}
