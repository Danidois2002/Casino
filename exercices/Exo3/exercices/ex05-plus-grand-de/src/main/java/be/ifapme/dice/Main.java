package be.ifapme.dice;

import java.util.Scanner;

/** Play "Plus grand ?" with a real die (▶ Run, once HigherDieGame works). */
public class Main {

    public static void main(String[] args) {
        HigherDieGame game = new HigherDieGame(new RandomDie());
        Scanner scanner = new Scanner(System.in);
        int money = 0;

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("Le dé montre : " + game.start());
            System.out.println("Le prochain sera… 1 - plus petit / 2 - égal / 3 - plus grand / 0 - quitter");
            String answer = scanner.nextLine().trim();

            Guess guess = null;
            switch (answer) {
                case "1" -> guess = Guess.LOWER;
                case "2" -> guess = Guess.EQUAL;
                case "3" -> guess = Guess.HIGHER;
                case "0" -> running = false;
                default -> System.out.println("Choix invalide.");
            }

            if (guess != null) {
                int gain = game.guess(guess);
                money = money + gain;
                System.out.println("Le dé montre : " + game.getLastRoll()
                        + (gain > 0 ? " → gagné, +" + gain + " € !" : " → perdu."));
                System.out.println("Total gagné : " + money + " €");
            }
        }
    }
}
