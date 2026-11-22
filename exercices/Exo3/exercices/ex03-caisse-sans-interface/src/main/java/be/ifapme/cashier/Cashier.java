package be.ifapme.cashier;

import java.util.List;

/**
 * The cashier makes the player pay for a basket: chips, drinks, tickets...
 * These classes have nothing in common for Java: the basket is a
 * List<Object>, and each kind of item must be recognized with instanceof.
 */
public class Cashier {

    /**
     * Total price of the basket, in euros.
     */
    public int total(List<Object> basket) {
        int total = 0;
        for (Object item : basket) {
            if (item instanceof Chip chip) {
                total = total + chip.getValue();
            } else if (item instanceof Drink drink) {
                total = total + drink.getPrice();
            } else if (item instanceof Ticket ticket) {
                total = total + ticket.getCost();
            } else if (item instanceof Snack snack) {
                total = total + snack.getPrice();
            }
        }
        return total;
    }

    /**
     * The receipt: one line per item, then the total.
     * "Jeton rouge : 5 €\nCoca : 3 €\nSoirée poker : 15 €\nTOTAL : 23 €\n"
     * A chip is written "Jeton " + its label.
     */
    public String receipt(List<Object> basket) {
        StringBuilder sb = new StringBuilder();
        for (Object item : basket) {
            if (item instanceof Chip chip) {
                sb.append("Jeton ").append(chip.getLabel()).append(" : ").append(chip.getValue()).append(" €\n");
            } else if (item instanceof Drink drink) {
                sb.append(drink.getName()).append(" : ").append(drink.getPrice()).append(" €\n");
            } else if (item instanceof Ticket ticket) {
                sb.append(ticket.getEvent()).append(" : ").append(ticket.getCost()).append(" €\n");
            } else if (item instanceof Snack snack) {
                sb.append(snack.getName()).append(" : ").append(snack.getPrice()).append(" €\n");
            }
        }
        sb.append("TOTAL : ").append(total(basket)).append(" €\n");
        return sb.toString();
    }
}
