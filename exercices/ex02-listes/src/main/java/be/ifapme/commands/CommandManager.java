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
        // TODO step 1
        throw new UnsupportedOperationException("À implémenter : add");
    }

    /** How many commands are in the list? */
    public int count() {
        // TODO step 1
        throw new UnsupportedOperationException("À implémenter : count");
    }

    /**
     * The menu text: one line per command, in the order they were added.
     * Example: "1 - Dire bonjour\n2 - Lancer un dé\n"
     * Empty list -> "" (empty text).
     */
    public String menuText() {
        // TODO step 2
        throw new UnsupportedOperationException("À implémenter : menuText");
    }

    /**
     * The command selected by what the user typed, or null if none matches.
     * Tip: Command already has isNumber(...).
     */
    public Command findByInput(String input) {
        // TODO step 3
        throw new UnsupportedOperationException("À implémenter : findByInput");
    }

    /**
     * Removes the command with this number.
     * Returns true if a command was removed, false if no command has this number.
     */
    public boolean remove(int number) {
        // TODO step 4
        throw new UnsupportedOperationException("À implémenter : remove");
    }
}
