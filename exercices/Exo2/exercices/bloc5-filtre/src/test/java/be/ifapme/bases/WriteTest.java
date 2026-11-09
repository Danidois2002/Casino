package be.ifapme.bases;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WriteTest {

    @Nested
    @DisplayName("C1 : pseudosStartingWith")
    class C1 {

        @Test
        @DisplayName("Garde les pseudos qui commencent par la lettre")
        void keepsMatchingPseudos() {
            assertEquals(List.of("Ali", "Anna"), Write.pseudosStartingWith(List.of("Ali", "Bob", "Anna"), "A"));
        }

        @Test
        @DisplayName("Aucun pseudo : liste vide")
        void noMatch_isEmpty() {
            assertEquals(List.of(), Write.pseudosStartingWith(List.of("Ali", "Bob"), "Z"));
        }
    }

    @Nested
    @DisplayName("C2 : doubled")
    class C2 {

        @Test
        @DisplayName("Chaque mise est doublée, dans l'ordre")
        void eachBetDoubled() {
            assertEquals(List.of(20, 10, 40), Write.doubled(List.of(10, 5, 20)));
        }

        @Test
        @DisplayName("La liste de départ n'est pas modifiée")
        void originalUnchanged() {
            List<Integer> bets = new ArrayList<>(List.of(10, 5));

            Write.doubled(bets);

            assertEquals(List.of(10, 5), bets);
        }
    }

    @Nested
    @DisplayName("C3 : solventPlayers")
    class C3 {

        @Test
        @DisplayName("Garde les pseudos dont le solde est positif")
        void keepsSolventPlayers() {
            assertEquals(List.of("Ali", "Anna"),
                    Write.solventPlayers(List.of("Ali", "Bob", "Anna"), List.of(50, 0, 12)));
        }

        @Test
        @DisplayName("Tout le monde est fauché : liste vide")
        void everybodyBroke_isEmpty() {
            assertEquals(List.of(), Write.solventPlayers(List.of("Ali", "Bob"), List.of(0, -5)));
        }
    }
}
