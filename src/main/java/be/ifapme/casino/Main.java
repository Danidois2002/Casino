package be.ifapme.casino;

import java.util.Scanner;

public class Main {

    // crée un lecteur qui lit ce que le user tape dans la console
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        menuAccueil();
        int choix = lireChoix();
        System.out.println("Choix lu : " + choix);
    }

    // méthode pour afficher le menu d'accueil
    private static void menuAccueil() {
        System.out.println("===== CASINO IFAPME =====");
        System.out.println("1 - Se connecter");
        System.out.println("2 - Créer un compte");
        System.out.println("3 - Quitter");
        System.out.print("Votre choix : ");
    }

    // méthode pour lire le choix du user
    private static int lireChoix() {
        String saisie = scanner.nextLine();
        return Integer.parseInt(saisie);
    }

}