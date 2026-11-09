package be.ifapme.cashier;

/**
 * Everything that can be paid at the cashier.
 *
 * Chip, Drink and Ticket are very different things (one is even an enum),
 * but from the cashier's point of view they share a CAPABILITY: they have
 * a description and a price. An interface describes exactly that.
 */
public interface Payable {

    String getDescription();

    int getPrice();
}
