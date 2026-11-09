package be.ifapme.commands;

/** Command that says hello. Everything else is inherited from Command. */
public class HelloCommand extends Command {

    public HelloCommand(int number) {
        super(number, "Dire bonjour");
    }

    @Override
    public String execute() {
        return "Bonjour !";
    }
}
