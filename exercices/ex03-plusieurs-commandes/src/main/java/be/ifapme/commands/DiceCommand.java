package be.ifapme.commands;

import java.util.Random;

/** Command that rolls a 6-sided die. */
public class DiceCommand {

    private final int number;
    private final String label;
    private final Random random = new Random();

    public DiceCommand(int number) {
        this.number = number;
        this.label = "Lancer un dé";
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

    public String commandToString() {
        return number + " - " + label;
    }

    public String execute() {
        int value = random.nextInt(6) + 1; // 1 to 6
        return "Vous avez fait " + value;
    }
}
