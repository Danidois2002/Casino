package be.ifapme.bases;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WriteTest {

    @Nested
    @DisplayName("C1 : worstResult")
    class C1 {

        @Test
        @DisplayName("Rend le pire résultat")
        void returnsWorst() {
            assertEquals(-10, Write.worstResult(List.of(5, -10, 20, -3)));
        }

        @Test
        @DisplayName("Fonctionne aussi si tout est positif")
        void allPositive() {
            assertEquals(3, Write.worstResult(List.of(8, 3, 12)));
        }
    }

    @Nested
    @DisplayName("C2 : highestBetOrZero")
    class C2 {

        @Test
        @DisplayName("Rend la plus grosse mise")
        void returnsHighest() {
            assertEquals(50, Write.highestBetOrZero(List.of(10, 50, 20)));
        }

        @Test
        @DisplayName("Sans mise : 0 (et pas de plantage)")
        void noBet_isZero() {
            assertEquals(0, Write.highestBetOrZero(List.of()));
        }
    }

    @Nested
    @DisplayName("C3 : gap")
    class C3 {

        @Test
        @DisplayName("Écart entre le meilleur et le pire")
        void gapBetweenBestAndWorst() {
            assertEquals(30, Write.gap(List.of(5, -10, 20)));
            assertEquals(6, Write.gap(List.of(8, 3, 9)));
        }

        @Test
        @DisplayName("Un seul résultat : écart 0")
        void singleResult_isZero() {
            assertEquals(0, Write.gap(List.of(4)));
        }
    }

    @Nested
    @DisplayName("C4 : bestPlayer")
    class C4 {

        @Test
        @DisplayName("Rend le pseudo du meilleur score")
        void returnsBestPlayer() {
            assertEquals("Bob", Write.bestPlayer(List.of("Ali", "Bob", "Anna"), List.of(12, 40, 7)));
            assertEquals("Anna", Write.bestPlayer(List.of("Ali", "Bob", "Anna"), List.of(1, 2, 3)));
        }

        @Test
        @DisplayName("Le premier joueur peut être le meilleur")
        void firstPlayerCanBeBest() {
            assertEquals("Ali", Write.bestPlayer(List.of("Ali", "Bob"), List.of(50, 40)));
        }
    }
}
