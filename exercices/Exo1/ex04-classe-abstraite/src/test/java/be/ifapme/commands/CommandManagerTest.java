package be.ifapme.commands;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CommandManagerTest {

    private CommandManager managerWith3Commands() {
        CommandManager manager = new CommandManager();
        manager.add(new HelloCommand(1));
        manager.add(new DiceCommand(2));
        manager.add(new CountCommand(3));
        return manager;
    }

    @Test
    @DisplayName("Le menu affiche une ligne par commande")
    void menuText() {
        assertEquals("1 - Dire bonjour\n2 - Lancer un dé\n3 - Compter jusqu'à 5\n",
                managerWith3Commands().menuText());
    }

    @Test
    @DisplayName("run exécute la commande choisie")
    void run_executesChosenCommand() {
        CommandManager manager = managerWith3Commands();

        assertEquals("Bonjour !", manager.run("1"));
        assertEquals("1 2 3 4 5", manager.run("3"));
    }

    @Test
    @DisplayName("run refuse un choix inconnu")
    void run_unknownChoice() {
        assertEquals("Choix invalide", managerWith3Commands().run("9"));
    }
}
