// package be.ifapme.cashier;
//
// import org.junit.jupiter.api.DisplayName;
// import org.junit.jupiter.api.Test;
//
// import java.util.List;
//
// import static org.junit.jupiter.api.Assertions.assertEquals;
//
// /*
//  * TÂCHE A : décommente ce fichier quand la classe Snack existe.
//  * IntelliJ : Ctrl+A puis Ctrl+/   (Mac : Cmd+A puis Cmd+/)
//  */
// class SnackTest {
//
//     @Test
//     @DisplayName("TÂCHE A : un snack est compté dans le total")
//     void snackInTotal() {
//         List<Payable> basket = List.of(new Snack("Croque-monsieur", 6), Chip.WHITE);
//         assertEquals(7, new Cashier().total(basket));
//     }
//
//     @Test
//     @DisplayName("TÂCHE A : un snack apparaît sur le ticket de caisse")
//     void snackOnReceipt() {
//         List<Payable> basket = List.of(new Snack("Croque-monsieur", 6));
//         assertEquals("Croque-monsieur : 6 €\nTOTAL : 6 €\n", new Cashier().receipt(basket));
//     }
// }
