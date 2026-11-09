package be.ifapme.cashier;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CashierTest {

    private final List<Payable> basket = List.of(Chip.RED, new Drink("Coca", 3), new Ticket("Soirée poker", 15));

    @Test
    @DisplayName("Le total additionne tous les articles")
    void total() {
        assertEquals(23, new Cashier().total(basket));
    }

    @Test
    @DisplayName("Un panier vide coûte 0 €")
    void emptyBasket() {
        assertEquals(0, new Cashier().total(List.of()));
    }

    @Test
    @DisplayName("TÂCHE B : le ticket de caisse")
    void taskB_receipt() {
        assertEquals("Jeton rouge : 5 €\nCoca : 3 €\nSoirée poker : 15 €\nTOTAL : 23 €\n",
                new Cashier().receipt(basket));
    }
}
