package be.ifapme.commands;

import java.util.ArrayList;
import java.util.List;

/**
 * Keeps the menu commands.
 *
 * The commands have NO common type: HelloCommand, DiceCommand and
 * CountCommand are 3 unrelated classes. The only type that can hold all of
 * them is Object, so every method has to ask "which class is it?"
 * with instanceof, then convert (cast) the object to that class.
 */
public class CommandManager {

    private final List<Object> commands = new ArrayList<>();

    public void add(Object command) {
        commands.add(command);
    }

    public int count() {
        return commands.size();
    }

    /** One line per command, e.g. "1 - Dire bonjour\n". */
    public String menuText() {
        String text = "";
        for (Object command : commands) {
            if (command instanceof HelloCommand hello) {
                text = text + hello.commandToString() + "\n";
            } else if (command instanceof DiceCommand dice) {
                text = text + dice.commandToString() + "\n";
            } else if (command instanceof CountCommand count) {
                text = text + count.commandToString() + "\n";
            }
        }
        return text;
    }

    /** Runs the command chosen by the user and returns its result. */
    public String run(String input) {
        for (Object command : commands) {
            if (command instanceof HelloCommand hello) {
                if (hello.isNumber(input)) {
                    return hello.execute();
                }
            } else if (command instanceof DiceCommand dice) {
                if (dice.isNumber(input)) {
                    return dice.execute();
                }
            } else if (command instanceof CountCommand count) {
                if (count.isNumber(input)) {
                    return count.execute();
                }
            }
        }
        return "Choix invalide";
    }
}
