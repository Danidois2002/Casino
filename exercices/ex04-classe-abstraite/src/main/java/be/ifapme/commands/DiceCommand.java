package be.ifapme.commands;

import java.util.Random;

/** Command that rolls a 6-sided die. */
public class DiceCommand extends Command {

    private final Random random = new Random();

    public DiceCommand(int number) {
        super(number, "Lancer un dé");
    }

    @Override
    public String execute() {
        int value = random.nextInt(6) + 1; // 1 to 6
        return "Vous avez fait " + value;
    }
}
