package be.ifapme.bases;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WriteTest {

    @Nested
    @DisplayName("C1 : findFirstLoss")
    class C1 {

        @Test
        @DisplayName("Rend la première perte")
        void returnsFirstLoss() {
            assertEquals(-10, Write.findFirstLoss(List.of(5, -10, 20, -3)));
        }

        @Test
        @DisplayName("Aucune perte : 0")
        void noLoss_isZero() {
            assertEquals(0, Write.findFirstLoss(List.of(5, 20)));
        }
    }

    @Nested
    @DisplayName("C2 : containsIgnoringCase")
    class C2 {

        @Test
        @DisplayName("Trouve le pseudo sans tenir compte des majuscules")
        void findsIgnoringCase() {
            assertTrue(Write.containsIgnoringCase(List.of("Ali", "Bob"), "bob"));
            assertTrue(Write.containsIgnoringCase(List.of("Ali", "Bob"), "ALI"));
        }

        @Test
        @DisplayName("Pseudo absent : false")
        void missingPseudo_isFalse() {
            assertFalse(Write.containsIgnoringCase(List.of("Ali", "Bob"), "Zoe"));
        }
    }

    @Nested
    @DisplayName("C3 : findPseudoStartingWith")
    class C3 {

        @Test
        @DisplayName("Rend le PREMIER pseudo qui commence par la lettre")
        void returnsFirstMatch() {
            assertEquals("Bob", Write.findPseudoStartingWith(List.of("Ali", "Bob", "Bea"), "B"));
        }

        @Test
        @DisplayName("Aucun pseudo : null")
        void noMatch_isNull() {
            assertNull(Write.findPseudoStartingWith(List.of("Ali", "Bob"), "Z"));
        }
    }

    @Nested
    @DisplayName("C4 : noLoss")
    class C4 {

        @Test
        @DisplayName("Tous positifs ou nuls : true")
        void allPositiveOrZero_isTrue() {
            assertTrue(Write.noLoss(List.of(5, 0, 20)));
        }

        @Test
        @DisplayName("Une seule perte, même à la fin : false")
        void oneLoss_isFalse() {
            assertFalse(Write.noLoss(List.of(5, 20, -1)));
            assertFalse(Write.noLoss(List.of(-1, 5)));
        }

        @Test
        @DisplayName("Liste vide : true (aucune perte)")
        void emptyList_isTrue() {
            assertTrue(Write.noLoss(List.of()));
        }
    }
}
