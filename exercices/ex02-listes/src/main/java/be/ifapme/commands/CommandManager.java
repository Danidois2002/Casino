package be.ifapme.commands;

import java.util.ArrayList;
import java.util.List;

/**
 * Keeps the commands of a menu in a list.
 */
public class CommandManager {

    // The list starts EMPTY: new ArrayList<>() creates an empty list.
    private final List<Command> commands = new ArrayList<>();

    /** Adds a command at the end of the list. */
    public void add(Command command) {
        commands.add(command);
    }

    /** How many commands are in the list? */
    public int count() {
        return commands.size();
    }

    /**
     * The menu text: one line per command, in the order they were added.
     * Example: "1 - Dire bonjour\n2 - Lancer un dé\n"
     * Empty list -> "" (empty text).
     */

    public String menuText() {
        StringBuilder menuText = new StringBuilder();

        for(Command currentCommand : commands) {
            var number = currentCommand.getNumber();
            var label = currentCommand.getLabel();

            var currentCommandDescription = number + " - " + label + "/n";

            menuText.append(currentCommandDescription);
        }

        return menuText.toString();

    }

    /**
     * The command selected by what the user typed, or null if none matches.
     * Tip: Command already has isNumber(...).
     */
    public Command findByInput(String input) {
        for (Command command : commands) {
            if (command.isNumber(input)){
                return command;
            }
        }
        return null;
    }

    /**
     * Removes the command with this number.
     * Returns true if a command was removed, false if no command has this number.
     */
    public boolean remove(int number) {
        Command command = findByInput(String.valueOf(number));

        if (command == null) {
            return false;
        }

        return commands.remove(command);

    }
}