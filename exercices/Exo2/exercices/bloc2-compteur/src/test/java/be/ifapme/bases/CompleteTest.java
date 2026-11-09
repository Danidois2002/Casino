package be.ifapme.bases;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CompleteTest {

    @Nested
    @DisplayName("B1 : countChips")
    class B1 {

        @Test
        @DisplayName("Compte les jetons de cette valeur")
        void countsChipsOfThisValue() {
            assertEquals(2, Complete.countChips(List.of(5, 10, 25, 10), 10));
            assertEquals(1, Complete.countChips(List.of(5, 10, 25, 10), 25));
        }

        @Test
        @DisplayName("Aucun jeton de cette valeur : 0")
        void noChipOfThisValue_isZero() {
            assertEquals(0, Complete.countChips(List.of(5, 10), 100));
        }
    }

    @Nested
    @DisplayName("B2 : countWins")
    class B2 {

        @Test
        @DisplayName("Compte les parties gagnées (le nombre, pas les gains)")
        void countsWins() {
            assertEquals(2, Complete.countWins(List.of(5, -10, 20, 0)));
        }

        @Test
        @DisplayName("Aucune partie gagnée : 0")
        void noWin_isZero() {
            assertEquals(0, Complete.countWins(List.of(-1, 0)));
        }
    }

    @Nested
    @DisplayName("B3 : countRedCards")
    class B3 {

        @Test
        @DisplayName("Compte les Coeur et les Carreau")
        void countsHeartsAndDiamonds() {
            assertEquals(3, Complete.countRedCards(List.of("Coeur", "Pique", "Carreau", "Coeur")));
        }

        @Test
        @DisplayName("Sans carte rouge : 0")
        void noRedCard_isZero() {
            assertEquals(0, Complete.countRedCards(List.of("Pique", "Trèfle")));
        }
    }
}
