package be.ifapme.commands;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CommandsTest {

    @Test
    @DisplayName("HelloCommand dit bonjour")
    void hello() {
        assertEquals("Bonjour !", new HelloCommand(1).execute());
    }

    @Test
    @DisplayName("DiceCommand donne toujours un nombre de 1 à 6")
    void dice_between1and6() {
        DiceCommand dice = new DiceCommand(2);
        for (int i = 0; i < 100; i++) {
            String result = dice.execute();
            int value = Integer.parseInt(result.replace("Vous avez fait ", ""));
            assertTrue(value >= 1 && value <= 6, "Valeur hors limites : " + value);
        }
    }

    @Test
    @DisplayName("CountCommand compte de 1 à 5")
    void count() {
        assertEquals("1 2 3 4 5", new CountCommand(3).execute());
    }

    @Test
    @DisplayName("Chaque commande s'affiche « numéro - libellé »")
    void commandToString_allCommands() {
        assertEquals("1 - Dire bonjour", new HelloCommand(1).commandToString());
        assertEquals("2 - Lancer un dé", new DiceCommand(2).commandToString());
        assertEquals("3 - Compter jusqu'à 5", new CountCommand(3).commandToString());
    }
}
