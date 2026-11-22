package be.ifapme.dice;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EvenOddGameTest {

    // TÂCHE A

    @Test
    @DisplayName("Le dé fait 4, je parie PAIR → +2 €")
    void fourEven() {
        assertEquals(2, new EvenOddGame(new FixedDie(4)).play(Parity.EVEN));
    }

    @Test
    @DisplayName("Le dé fait 3, je parie PAIR → 0 €")
    void threeEven() {
        assertEquals(0, new EvenOddGame(new FixedDie(3)).play(Parity.EVEN));
    }

    @Test
    @DisplayName("Le dé fait 3, je parie IMPAIR → +2 €")
    void threeOdd() {
        assertEquals(2, new EvenOddGame(new FixedDie(3)).play(Parity.ODD));
    }

    // TÂCHE B

    @Test
    @DisplayName("Le dé fait 6, je parie PAIR → +4 €")
    void sixEven() {
        assertEquals(4, new EvenOddGame(new FixedDie(6)).play(Parity.EVEN));
    }

    @Test
    @DisplayName("Le dé fait 6, je parie IMPAIR → 0 €")
    void sixOdd() {
        assertEquals(0, new EvenOddGame(new FixedDie(6)).play(Parity.ODD));
    }

    // BONUS : un dé écrit en une ligne, sans classe

    @Test
    @DisplayName("BONUS : dé en lambda () -> 4")
    void lambdaDie() {
        Die four = () -> 4;
        assertEquals(2, new EvenOddGame(four).play(Parity.EVEN));
    }
}
