package be.ifapme.bases;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CompleteTest {

    @Nested
    @DisplayName("B1 : chipsAtLeast")
    class B1 {

        @Test
        @DisplayName("Garde les jetons d'au moins min, dans l'ordre")
        void keepsChipsAtLeastMin() {
            assertEquals(List.of(10, 25), Complete.chipsAtLeast(List.of(5, 10, 25, 1), 10));
        }

        @Test
        @DisplayName("Aucun jeton assez gros : liste vide")
        void noneBigEnough_isEmpty() {
            assertEquals(List.of(), Complete.chipsAtLeast(List.of(5, 1), 10));
        }
    }

    @Nested
    @DisplayName("B2 : losses")
    class B2 {

        @Test
        @DisplayName("Garde seulement les pertes")
        void keepsOnlyLosses() {
            assertEquals(List.of(-10, -3), Complete.losses(List.of(5, -10, 20, -3)));
        }

        @Test
        @DisplayName("Aucune perte : liste vide")
        void noLoss_isEmpty() {
            assertEquals(List.of(), Complete.losses(List.of(5, 0)));
        }
    }

    @Nested
    @DisplayName("B3 : redCards")
    class B3 {

        @Test
        @DisplayName("Garde les Coeur et les Carreau")
        void keepsHeartsAndDiamonds() {
            assertEquals(List.of("7 Coeur", "As Carreau"),
                    Complete.redCards(List.of("7 Coeur", "Roi Pique", "As Carreau")));
        }

        @Test
        @DisplayName("Aucune carte rouge : liste vide")
        void noRedCard_isEmpty() {
            assertEquals(List.of(), Complete.redCards(List.of("Roi Pique", "2 Trèfle")));
        }
    }
}
