package be.ifapme.commands;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CommandManagerTest {

    @Nested
    @DisplayName("Étape 1 : add et count")
    class Step1 {

        @Test
        @DisplayName("Un nouveau gestionnaire ne contient aucune commande")
        void newManager_isEmpty() {
            CommandManager manager = new CommandManager();

            assertEquals(0, manager.count());
        }

        @Test
        @DisplayName("Chaque ajout augmente le nombre de commandes")
        void add_increasesCount() {
            CommandManager manager = new CommandManager();

            manager.add(new Command(1, "Dire bonjour"));
            manager.add(new Command(2, "Lancer un dé"));

            assertEquals(2, manager.count());
        }
    }

    @Nested
    @DisplayName("Étape 2 : menuText")
    class Step2 {

        @Test
        @DisplayName("Sans commande, le menu est vide")
        void emptyMenu() {
            CommandManager manager = new CommandManager();

            assertEquals("", manager.menuText());
        }

        @Test
        @DisplayName("Une ligne par commande, dans l'ordre d'ajout")
        void oneLinePerCommand_inOrder() {
            CommandManager manager = new CommandManager();
            manager.add(new Command(1, "Dire bonjour"));
            manager.add(new Command(2, "Lancer un dé"));
            manager.add(new Command(3, "Compter jusqu'à 5"));

            String text = manager.menuText();

            assertEquals("1 - Dire bonjour\n2 - Lancer un dé\n3 - Compter jusqu'à 5\n", text);
        }
    }

    @Nested
    @DisplayName("Étape 3 : findByInput")
    class Step3 {

        @Test
        @DisplayName("Retrouve la commande correspondant à la saisie")
        void findsMatchingCommand() {
            CommandManager manager = new CommandManager();
            Command hello = new Command(1, "Dire bonjour");
            Command dice = new Command(2, "Lancer un dé");
            manager.add(hello);
            manager.add(dice);

            assertSame(dice, manager.findByInput("2"));
            assertSame(hello, manager.findByInput(" 1 "));
        }

        @Test
        @DisplayName("Renvoie null si aucune commande ne correspond")
        void unknownNumber_returnsNull() {
            CommandManager manager = new CommandManager();
            manager.add(new Command(1, "Dire bonjour"));

            assertNull(manager.findByInput("7"));
            assertNull(manager.findByInput("abc"));
        }
    }

    @Nested
    @DisplayName("Étape 4 : remove")
    class Step4 {

        @Test
        @DisplayName("Supprime la commande et renvoie true")
        void removesExistingCommand() {
            CommandManager manager = new CommandManager();
            manager.add(new Command(1, "Dire bonjour"));
            manager.add(new Command(2, "Lancer un dé"));

            boolean removed = manager.remove(1);

            assertTrue(removed);
            assertEquals(1, manager.count());
            assertEquals("2 - Lancer un dé\n", manager.menuText());
        }

        @Test
        @DisplayName("Renvoie false si le numéro n'existe pas")
        void unknownNumber_returnsFalse() {
            CommandManager manager = new CommandManager();
            manager.add(new Command(1, "Dire bonjour"));

            assertFalse(manager.remove(9));
            assertEquals(1, manager.count());
        }
    }
}
