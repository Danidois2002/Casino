package be.ifapme.bases;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CompleteTest {

    @Nested
    @DisplayName("B1 : totalChips")
    class B1 {

        @Test
        @DisplayName("Additionne tous les jetons")
        void sumsAllChips() {
            assertEquals(40, Complete.totalChips(List.of(5, 10, 25)));
        }

        @Test
        @DisplayName("Sans jeton, le total vaut 0")
        void emptyList_isZero() {
            assertEquals(0, Complete.totalChips(List.of()));
        }
    }

    @Nested
    @DisplayName("B2 : totalMultiplier")
    class B2 {

        @Test
        @DisplayName("Multiplie tous les multiplicateurs")
        void multipliesAll() {
            assertEquals(6, Complete.totalMultiplier(List.of(2, 3)));
            assertEquals(24, Complete.totalMultiplier(List.of(2, 3, 4)));
        }

        @Test
        @DisplayName("Sans multiplicateur, le résultat vaut 1")
        void emptyList_isOne() {
            assertEquals(1, Complete.totalMultiplier(List.of()));
        }
    }

    @Nested
    @DisplayName("B3 : cardsText")
    class B3 {

        @Test
        @DisplayName("Chaque carte entre crochets, dans l'ordre")
        void eachCardInBrackets() {
            assertEquals("[As][Roi][Dame]", Complete.cardsText(List.of("As", "Roi", "Dame")));
        }

        @Test
        @DisplayName("Sans carte, le texte est vide")
        void emptyList_isEmptyText() {
            assertEquals("", Complete.cardsText(List.of()));
        }
    }
}
