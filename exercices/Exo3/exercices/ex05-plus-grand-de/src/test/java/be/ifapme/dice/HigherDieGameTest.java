package be.ifapme.dice;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HigherDieGameTest {

    @Test
    @DisplayName("start() renvoie la première valeur du dé")
    void startReturnsFirstRoll() {
        HigherDieGame game = new HigherDieGame(new SequenceDie(3, 5));
        assertEquals(3, game.start());
    }

    @Test
    @DisplayName("Bon pari « plus grand » : 5 €")
    void rightHigher() {
        HigherDieGame game = new HigherDieGame(new SequenceDie(3, 5));
        game.start();
        assertEquals(5, game.guess(Guess.HIGHER));
    }

    @Test
    @DisplayName("Bon pari « plus petit » : 5 €")
    void rightLower() {
        HigherDieGame game = new HigherDieGame(new SequenceDie(5, 2));
        game.start();
        assertEquals(5, game.guess(Guess.LOWER));
    }

    @Test
    @DisplayName("Bon pari « égal » : 50 €")
    void rightEqual() {
        HigherDieGame game = new HigherDieGame(new SequenceDie(4, 4));
        game.start();
        assertEquals(50, game.guess(Guess.EQUAL));
    }

    @Test
    @DisplayName("Mauvais pari : 0 €")
    void wrongGuess() {
        HigherDieGame game = new HigherDieGame(new SequenceDie(3, 5));
        game.start();
        assertEquals(0, game.guess(Guess.LOWER));
    }

    @Test
    @DisplayName("Je parie « plus grand » et c'est égal : 0 €")
    void higherButEqual() {
        HigherDieGame game = new HigherDieGame(new SequenceDie(4, 4));
        game.start();
        assertEquals(0, game.guess(Guess.HIGHER));
    }

    @Test
    @DisplayName("getLastRoll() renvoie la valeur du 2e lancer")
    void lastRollIsSecondRoll() {
        HigherDieGame game = new HigherDieGame(new SequenceDie(3, 5));
        game.start();
        game.guess(Guess.HIGHER);
        assertEquals(5, game.getLastRoll());
    }
}
