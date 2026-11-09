package be.ifapme.bases;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WriteTest {

    @Nested
    @DisplayName("C1 : balanceAfter")
    class C1 {

        @Test
        @DisplayName("Part du solde de départ et ajoute chaque résultat")
        void startsFromStartAndAddsResults() {
            assertEquals(65, Write.balanceAfter(50, List.of(5, -10, 20)));
        }

        @Test
        @DisplayName("Sans partie, le solde ne change pas")
        void noGame_balanceUnchanged() {
            assertEquals(50, Write.balanceAfter(50, List.of()));
        }
    }

    @Nested
    @DisplayName("C2 : totalLosses")
    class C2 {

        @Test
        @DisplayName("Additionne seulement les pertes, en positif")
        void sumsOnlyLosses() {
            assertEquals(13, Write.totalLosses(List.of(5, -10, 20, -3)));
        }

        @Test
        @DisplayName("Sans perte, le total vaut 0")
        void noLoss_isZero() {
            assertEquals(0, Write.totalLosses(List.of(5, 20, 0)));
        }
    }

    @Nested
    @DisplayName("C3 : initials")
    class C3 {

        @Test
        @DisplayName("Première lettre de chaque pseudo, en majuscule")
        void firstLetterOfEach_upperCase() {
            assertEquals("JMA", Write.initials(List.of("Justin", "marie", "Ali")));
        }

        @Test
        @DisplayName("Sans joueur, le texte est vide")
        void noPlayer_isEmptyText() {
            assertEquals("", Write.initials(List.of()));
        }
    }

    @Nested
    @DisplayName("C4 : historyText")
    class C4 {

        @Test
        @DisplayName("Une ligne par résultat, avec + devant les gains")
        void oneLinePerResult_withSign() {
            assertEquals("+5\n-10\n0\n", Write.historyText(List.of(5, -10, 0)));
        }

        @Test
        @DisplayName("Sans partie, l'historique est vide")
        void noGame_isEmptyText() {
            assertEquals("", Write.historyText(List.of()));
        }
    }
}
