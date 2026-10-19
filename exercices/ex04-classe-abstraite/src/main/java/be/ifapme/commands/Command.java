package be.ifapme.commands;

/**
 * What ALL commands have in common, written ONCE.
 *
 * abstract class = an "incomplete" class:
 *   - it cannot be created directly (new Command(...) does not compile);
 *   - it is used as a parent: HelloCommand extends Command;
 *   - it can contain finished code (getNumber, isNumber, commandToString)
 *     AND abstract methods (execute) that each child MUST write.
 */
public abstract class Command {

    private final int number;
    private final String label;

    /** Called by the children with super(number, label). */
    protected Command(int number, String label) {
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

    public String commandToString() {
        return number + " - " + label;
    }

    /** What the command does. No body here: each child writes its own. */
    public abstract String execute();
}
