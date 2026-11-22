package be.ifapme.cashier;

import java.util.List;

/**
 * The cashier only knows "Payable" things: it does not care whether it is
 * a chip, a drink or a ticket.
 */
public class Cashier {

    /** Total price of the basket, in euros. */
    public int total(List<Payable> basket) {
        int total = 0;
        for (Payable item : basket) {
            total = total + item.getPrice();
        }
        return total;
    }

    /**
     * The receipt: one line per item, then the total.
     *   "Jeton rouge : 5 €\nCoca : 3 €\nSoirée poker : 15 €\nTOTAL : 23 €\n"
     */
    public String receipt(List<Payable> basket) {
        String receipt = "";
        for (Payable item : basket) {
            receipt = receipt + item.getDescription() + " : " + item.getPrice() + " €\n";
        }
        receipt = receipt + "TOTAL : " + total(basket) + " €\n";
        return receipt;
    }
}