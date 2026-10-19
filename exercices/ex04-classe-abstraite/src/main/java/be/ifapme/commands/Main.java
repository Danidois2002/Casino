package be.ifapme.commands;

import java.util.Scanner;

/** Small console menu to try the commands (▶ Run). */
public class Main {

    public static void main(String[] args) {
        CommandManager manager = new CommandManager();
        manager.add(new HelloCommand(1));
        manager.add(new DiceCommand(2));
        manager.add(new CountCommand(3));

        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.print(manager.menuText());
            System.out.println("0 - Quitter");
            String input = scanner.nextLine();
            if (input.trim().equals("0")) {
                running = false;
            } else {
                System.out.println(manager.run(input));
            }
        }
        System.out.println("Au revoir !");
    }
}
