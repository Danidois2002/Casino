package be.ifapme.casino;

import java.util.Scanner;

public class Main {

    // crée un lecteur qui lit ce que le user tape dans la console
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        menuAccueil();
    }

    // Affiche le menu d'accueil et gère les choix jusqu'à « Quitter »
    private static void menuAccueil() {
        int choix = 0;

        while (choix != 3) {
            System.out.println("===== CASINO IFAPME =====");
            System.out.println("1 - Se connecter");
            System.out.println("2 - Créer un compte");
            System.out.println("3 - Quitter");
            System.out.print("Votre choix : ");

            choix = lireChoix();

            switch (choix) {
                case 1 -> {
                    System.out.println("Vous avez choisi : Se connecter");
                }
                case 2 -> {
                    System.out.println("Vous avez choisi : Créer un compte");
                    System.out.println("Appuyer sur Entrée pour continuer");
                    scanner.nextLine();
                }
                case 3 -> {
                    System.out.println("Au revoir !");
                }
            }
        }
    }

    // méthode pour lire le choix du user
    private static int lireChoix() {
        String saisie = scanner.nextLine();
        return Integer.parseInt(saisie);
    }

}