package be.ifapme.casino.menu;

import be.ifapme.casino.blackjack.Blackjack;

import java.util.Scanner;

public class JouerBlackjack extends EntreeMenu {
    private final Scanner scanner;
    private int solde = 100;

    public JouerBlackjack(int numero, Scanner scanner) {
        super(numero, "Jouer au Blackjack");
        this.scanner = scanner;
    }

    @Override
    public boolean executer() {
        if (solde == 0) {
            System.out.println("Vous n'avez plus d'argent, gagnez-en d'abord avec « Plus grand ? ».");
            return true;
        }

        int mise = demanderMise();
        Blackjack partie = new Blackjack();
        System.out.println("Carte visible du croupier : " + partie.getCroupier().premiereCarte());

        boolean continuer = true;
        while (continuer && partie.getJoueur().valeur() < 21) {
            System.out.println("Votre main : " + partie.getJoueur());
            System.out.print("1 - Tirer une carte, 2 - Rester : ");
            String choix = scanner.nextLine();
            if (choix.equals("1")) {
                partie.joueurTire();
            } else if (choix.equals("2")) {
                continuer = false;
            } else {
                System.out.println("Choix invalide.");
            }
        }
        System.out.println("Votre main : " + partie.getJoueur());

        if (!partie.getJoueur().aDepasse()) {
            partie.croupierJoue();
        }
        System.out.println("Main du croupier : " + partie.getCroupier());

        int gain = partie.gain(mise);
        solde += gain;
        if (gain > 0) {
            System.out.println("Gagné ! +" + gain + " €");
        } else if (gain < 0) {
            System.out.println("Perdu... " + gain + " €");
        } else {
            System.out.println("Égalité.");
        }
        System.out.println("Votre solde : " + solde + " €");
        return true;
    }

    private int demanderMise() {
        while (true) {
            System.out.print("Votre mise (1 à " + solde + " €) : ");
            int mise = Menu.convertirChoix(scanner.nextLine());
            if (Blackjack.miseValide(mise, solde)) {
                return mise;
            }
            System.out.println("Mise invalide.");
        }
    }
}
