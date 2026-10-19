package be.ifapme.commands;

import java.util.ArrayList;
import java.util.List;

/**
 * Keeps the menu commands.
 *
 * All commands are "a Command": the list is a List<Command>, and the
 * manager does not need to know WHICH command it holds.
 * command.execute() calls the right version (Hello, Dice...) by itself:
 * this is POLYMORPHISM.
 */
public class CommandManager {

    private final List<Command> commands = new ArrayList<>();

    public void add(Command command) {
        commands.add(command);
    }

    public int count() {
        return commands.size();
    }

    /** One line per command, e.g. "1 - Dire bonjour\n". */
    public String menuText() {
        String text = "";
        for (Command command : commands) {
            text = text + command.commandToString() + "\n";
        }
        return text;
    }

    /** Runs the command chosen by the user and returns its result. */
    public String run(String input) {
        for (Command command : commands) {
            if (command.isNumber(input)) {
                return command.execute();
            }
        }
        return "Choix invalide";
    }
}
