package be.ifapme.bases;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CompleteTest {

    @Nested
    @DisplayName("B1 : highestBet")
    class B1 {

        @Test
        @DisplayName("Rend la plus grosse mise, où qu'elle soit")
        void returnsHighest() {
            assertEquals(50, Complete.highestBet(List.of(10, 50, 20)));
            assertEquals(50, Complete.highestBet(List.of(10, 20, 50)));
        }

        @Test
        @DisplayName("Une seule mise : c'est elle")
        void singleBet() {
            assertEquals(7, Complete.highestBet(List.of(7)));
        }
    }

    @Nested
    @DisplayName("B2 : lowestBalance")
    class B2 {

        @Test
        @DisplayName("Rend le plus petit solde")
        void returnsLowest() {
            assertEquals(12, Complete.lowestBalance(List.of(50, 12, 30)));
        }

        @Test
        @DisplayName("Fonctionne aussi avec des soldes négatifs")
        void worksWithNegatives() {
            assertEquals(-8, Complete.lowestBalance(List.of(5, -8, 0)));
        }
    }

    @Nested
    @DisplayName("B3 : longestPseudo")
    class B3 {

        @Test
        @DisplayName("Rend le pseudo le plus long")
        void returnsLongest() {
            assertEquals("Justin", Complete.longestPseudo(List.of("Ali", "Justin", "Anna")));
        }

        @Test
        @DisplayName("À égalité, rend le premier")
        void tie_returnsFirst() {
            assertEquals("Anna", Complete.longestPseudo(List.of("Ali", "Anna", "Zoey")));
        }
    }
}
