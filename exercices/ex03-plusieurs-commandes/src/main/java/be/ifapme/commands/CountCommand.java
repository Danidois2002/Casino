package be.ifapme.commands;

/** Command that counts from 1 to 5. */
public class CountCommand {

    private final int number;
    private final String label;

    public CountCommand(int number) {
        this.number = number;
        this.label = "Compter jusqu'à 5";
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
        String text = "";
        for (int i = 1; i <= 5; i++) {
            text = text + i;
            if (i < 5) {
                text = text + " ";
            }
        }
        return text;
    }
}
