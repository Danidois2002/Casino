package be.ifapme.dice;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EvenOddGameTest {

    @Test
    @DisplayName("Le dé donne toujours un nombre de 1 à 6")
    void rollBetween1and6() {
        EvenOddGame game = new EvenOddGame();
        for (int i = 0; i < 100; i++) {
            game.play(Parity.EVEN);
            int roll = game.getLastRoll();
            assertTrue(roll >= 1 && roll <= 6, "Valeur hors limites : " + roll);
        }
    }

    @Test
    @DisplayName("Le gain vaut toujours 0 ou 2 €")
    void gainIs0or2() {
        EvenOddGame game = new EvenOddGame();
        for (int i = 0; i < 100; i++) {
            int gain = game.play(Parity.ODD);
            assertTrue(gain == 0 || gain == 2, "Gain inattendu : " + gain);
        }
    }

    @Test
    @DisplayName("TÂCHE A : le dé fait 4, je parie PAIR → je gagne 2 €")
    void roll4BetEvenWins2() {
        EvenOddGame game = new EvenOddGame();
        int gain = game.play(Parity.EVEN);
        while (game.getLastRoll() != 4) {
            gain = game.play(Parity.EVEN);
        }
        assertEquals(2, gain);
    }

    @Test
    @DisplayName("TÂCHE A : le dé fait 3, je parie PAIR → je gagne 0 €")
    void roll3BetEvenWins0() {
        EvenOddGame game = new EvenOddGame();
        int gain = game.play(Parity.EVEN);
        while (game.getLastRoll() != 3) {
            gain = game.play(Parity.EVEN);
        }
        assertEquals(0, gain);
    }

    @Test
    @DisplayName("TÂCHE B : le dé fait 6, je parie PAIR → je gagne 4 €")
    void roll6BetEvenWins4() {
        EvenOddGame game = new EvenOddGame();
        int gain = game.play(Parity.EVEN);
        while (game.getLastRoll() != 6) {
            gain = game.play(Parity.EVEN);
        }
        assertEquals(4, gain);
    }
}