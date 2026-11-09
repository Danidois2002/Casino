package be.ifapme.cashier;

/** A ticket for a casino event (poker evening, show...). */
public class Ticket {

    private final String event;
    private final int cost;

    public Ticket(String event, int cost) {
        this.event = event;
        this.cost = cost;
    }

    public String getEvent() {
        return event;
    }

    public int getCost() {
        return cost;
    }
}
