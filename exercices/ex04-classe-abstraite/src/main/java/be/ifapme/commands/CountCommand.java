package be.ifapme.commands;

/** Command that counts from 1 to 5. */
public class CountCommand extends Command {

    public CountCommand(int number) {
        super(number, "Compter jusqu'à 5");
    }

    @Override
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
