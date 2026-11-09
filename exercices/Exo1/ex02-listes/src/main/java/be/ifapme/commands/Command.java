package be.ifapme.commands;

/**
 * A menu command: a number to type and a label to display.
 * (Solution of exercise 1, given.)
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

    public boolean isNumber(String input) {
        return input != null && input.trim().equals(String.valueOf(number));
    }
}
