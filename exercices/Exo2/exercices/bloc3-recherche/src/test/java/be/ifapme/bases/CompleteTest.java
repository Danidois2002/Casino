package be.ifapme.bases;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CompleteTest {

    @Nested
    @DisplayName("B1 : findFirstBigBet")
    class B1 {

        @Test
        @DisplayName("Rend la PREMIÈRE mise au-dessus de la limite")
        void returnsFirstAboveLimit() {
            assertEquals(20, Complete.findFirstBigBet(List.of(5, 20, 50), 10));
        }

        @Test
        @DisplayName("Aucune mise au-dessus : -1")
        void noneAbove_isMinusOne() {
            assertEquals(-1, Complete.findFirstBigBet(List.of(5, 10), 10));
        }
    }

    @Nested
    @DisplayName("B2 : containsPseudo")
    class B2 {

        @Test
        @DisplayName("Trouve le pseudo, même en fin de liste")
        void findsPseudoAnywhere() {
            assertTrue(Complete.containsPseudo(List.of("Ali", "Bob", "Anna"), "Ali"));
            assertTrue(Complete.containsPseudo(List.of("Ali", "Bob", "Anna"), "Anna"));
        }

        @Test
        @DisplayName("Pseudo absent : false")
        void missingPseudo_isFalse() {
            assertFalse(Complete.containsPseudo(List.of("Ali", "Bob"), "Zoe"));
        }
    }

    @Nested
    @DisplayName("B3 : indexOfCard")
    class B3 {

        @Test
        @DisplayName("Rend la position de la carte (en partant de 0)")
        void returnsPosition() {
            assertEquals(1, Complete.indexOfCard(List.of("Roi", "As", "Dame"), "As"));
            assertEquals(0, Complete.indexOfCard(List.of("Roi", "As", "Dame"), "Roi"));
        }

        @Test
        @DisplayName("Carte absente : -1")
        void missingCard_isMinusOne() {
            assertEquals(-1, Complete.indexOfCard(List.of("Roi", "As"), "Valet"));
        }
    }
}
