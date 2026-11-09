package be.ifapme.dice;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class RandomDieTest {

    @Test
    @DisplayName("Le vrai dé donne toujours un nombre de 1 à 6")
    void rollBetween1and6() {
        Die die = new RandomDie();
        for (int i = 0; i < 100; i++) {
            int roll = die.roll();
            assertTrue(roll >= 1 && roll <= 6, "Valeur hors limites : " + roll);
        }
    }
}
