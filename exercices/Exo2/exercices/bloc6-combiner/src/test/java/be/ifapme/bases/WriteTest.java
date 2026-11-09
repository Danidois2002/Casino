package be.ifapme.bases;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class WriteTest {

    @Nested
    @DisplayName("C1 : averageBet")
    class C1 {

        @Test
        @DisplayName("Moyenne des mises, arrondie vers le bas")
        void averageRoundedDown() {
            assertEquals(11, Write.averageBet(List.of(10, 5, 20)));
            assertEquals(10, Write.averageBet(List.of(10)));
        }

        @Test
        @DisplayName("Sans mise : 0 (et pas de plantage)")
        void noBet_isZero() {
            assertEquals(0, Write.averageBet(List.of()));
        }
    }

    @Nested
    @DisplayName("C2 : countAboveAverage")
    class C2 {

        @Test
        @DisplayName("Compte les scores strictement au-dessus de la moyenne")
        void countsAboveAverage() {
            assertEquals(2, Write.countAboveAverage(List.of(10, 20, 30, 40)));
            assertEquals(1, Write.countAboveAverage(List.of(1, 1, 1, 9)));
        }

        @Test
        @DisplayName("Tous égaux : personne au-dessus")
        void allEqual_isZero() {
            assertEquals(0, Write.countAboveAverage(List.of(5, 5, 5)));
        }

        @Test
        @DisplayName("Sans score : 0 (et pas de plantage)")
        void noScore_isZero() {
            assertEquals(0, Write.countAboveAverage(List.of()));
        }
    }

    @Nested
    @DisplayName("C3 : richestActivePlayer")
    class C3 {

        @Test
        @DisplayName("Le plus riche parmi ceux qui ont joué")
        void richestAmongActive() {
            assertEquals("Anna", Write.richestActivePlayer(
                    List.of("Ali", "Bob", "Anna"), List.of(500, 80, 120), List.of(0, 3, 5)));
        }

        @Test
        @DisplayName("Le premier joueur actif peut être le plus riche")
        void firstActiveCanBeRichest() {
            assertEquals("Bob", Write.richestActivePlayer(
                    List.of("Ali", "Bob", "Anna"), List.of(500, 300, 120), List.of(0, 1, 5)));
        }

        @Test
        @DisplayName("Fonctionne même si les soldes actifs sont négatifs")
        void worksWithNegativeBalances() {
            assertEquals("Bob", Write.richestActivePlayer(
                    List.of("Ali", "Bob", "Anna"), List.of(500, -5, -20), List.of(0, 1, 2)));
        }

        @Test
        @DisplayName("Personne n'a joué : null")
        void nobodyPlayed_isNull() {
            assertNull(Write.richestActivePlayer(
                    List.of("Ali", "Bob"), List.of(500, 80), List.of(0, 0)));
        }
    }
}
