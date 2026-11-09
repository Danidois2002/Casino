package be.ifapme.commands;

/** Command that says hello. */
public class HelloCommand {

    private final int number;
    private final String label;

    public HelloCommand(int number) {
        this.number = number;
        this.label = "Dire bonjour";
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
        return "Bonjour !";
    }
}
