package be.ifapme.bases;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WriteTest {

    @Nested
    @DisplayName("C1 : countBroke")
    class C1 {

        @Test
        @DisplayName("Compte les soldes à 0 ou négatifs")
        void countsZeroOrNegative() {
            assertEquals(2, Write.countBroke(List.of(50, 0, 12, -5)));
        }

        @Test
        @DisplayName("Personne n'est fauché : 0")
        void nobodyBroke_isZero() {
            assertEquals(0, Write.countBroke(List.of(1, 100)));
        }
    }

    @Nested
    @DisplayName("C2 : countLongPseudos")
    class C2 {

        @Test
        @DisplayName("Compte les pseudos d'au moins minLength lettres")
        void countsLongPseudos() {
            assertEquals(2, Write.countLongPseudos(List.of("Ali", "Justin", "Anna"), 4));
        }

        @Test
        @DisplayName("Sans joueur : 0")
        void noPlayer_isZero() {
            assertEquals(0, Write.countLongPseudos(List.of(), 4));
        }
    }

    @Nested
    @DisplayName("C3 : countAces")
    class C3 {

        @Test
        @DisplayName("Compte les cartes qui commencent par As")
        void countsAces() {
            assertEquals(2, Write.countAces(List.of("As de Pique", "Roi de Coeur", "As de Trèfle")));
        }

        @Test
        @DisplayName("Sans as : 0")
        void noAce_isZero() {
            assertEquals(0, Write.countAces(List.of("Roi de Coeur")));
        }
    }

    @Nested
    @DisplayName("C4 : winPercentage")
    class C4 {

        @Test
        @DisplayName("Pourcentage de parties gagnées, arrondi vers le bas")
        void percentageRoundedDown() {
            assertEquals(66, Write.winPercentage(List.of(5, -10, 20)));
            assertEquals(50, Write.winPercentage(List.of(5, -10)));
            assertEquals(100, Write.winPercentage(List.of(1)));
        }

        @Test
        @DisplayName("Sans partie : 0 (et pas de plantage)")
        void noGame_isZero() {
            assertEquals(0, Write.winPercentage(List.of()));
        }
    }
}
