package be.ifapme.commands;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Every test follows the same 3 steps (AAA):
 *   Arrange : prepare the objects
 *   Act     : call the method being tested
 *   Assert  : check the result
 */
class CommandTest {

    @Test
    @DisplayName("Taper le numéro de la commande la sélectionne")
    void sameNumber_returnsTrue() {
        // Arrange
        Command command = new Command(1, "Dire bonjour");

        // Act
        boolean result = command.isNumber("1");

        // Assert
        assertTrue(result);
    }

    @Test
    @DisplayName("Taper un autre numéro ne la sélectionne pas")
    void otherNumber_returnsFalse() {
        Command command = new Command(1, "Dire bonjour");

        assertFalse(command.isNumber("2"));
    }

    @Test
    @DisplayName("Un numéro à deux chiffres fonctionne aussi")
    void twoDigitNumber() {
        Command command = new Command(12, "Commande douze");

        assertTrue(command.isNumber("12"));
        assertFalse(command.isNumber("1"));
    }

    @Test
    @DisplayName("Les espaces autour du numéro sont ignorés")
    void spacesAreIgnored() {
        Command command = new Command(1, "Dire bonjour");

        assertTrue(command.isNumber("  1 "));
    }

    @Test
    @DisplayName("Du texte n'est pas un numéro")
    void text_returnsFalse() {
        Command command = new Command(1, "Dire bonjour");

        assertFalse(command.isNumber("abc"));
    }

    @Test
    @DisplayName("Une saisie vide n'est pas un numéro")
    void empty_returnsFalse() {
        Command command = new Command(1, "Dire bonjour");

        assertFalse(command.isNumber(""));
    }

    @Test
    @DisplayName("null n'est pas un numéro (et ne fait pas planter)")
    void null_returnsFalse() {
        Command command = new Command(1, "Dire bonjour");

        assertFalse(command.isNumber(null));
    }
}
