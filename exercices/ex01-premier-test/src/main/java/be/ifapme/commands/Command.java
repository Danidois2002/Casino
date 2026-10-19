package be.ifapme.commands;

/**
 * A menu command: a number to type and a label to display.
 * Example: 1 - Dire bonjour
 */
public class Command {

    private final int number;
    private final String label;

    public Command(int number, String label) {
        this.number = number;
        this.label = label;
    }

    public int getNumber() {
        return number;
    }

    public String getLabel() {
        return label;
    }

    /**
     * Does the text typed by the user select this command?
     * Example for command 1: "1" -> true, "2" -> false, "abc" -> false.
     */
    public boolean isNumber(String input) {
        if (input == null) {
            return false;
        }

        String saisie = input.trim();
        String numero = String.valueOf(number);

        return saisie.equals(numero);
    }
}
