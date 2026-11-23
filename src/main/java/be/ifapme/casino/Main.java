package be.ifapme.casino;
import java.util.Scanner;

public class Main {

    // crée un lecteur qui lit ce que l'utilisateur tape dans la console
    private static final Scanner scanner = new Scanner(System.in);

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
                    menuJoueur();
                }
                case 2 -> {
                    System.out.println("Vous avez choisi : Créer un compte");
                    System.out.println("Bientôt disponible");
                    System.out.println("Appuyer sur Entrée pour continuer");
                    scanner.nextLine();
                }
                case 3 -> {
                    System.out.println("Au revoir !");
                }
                default -> {
                    System.out.println("Choix invalide : entrez un nombre de 1 à 3.");
                }
            }
        }
    }

    // Affiche le menu du joueur et gère les choix jusqu'à la déconnexion
    private static void menuJoueur() {
        int choix = 0;

        while (choix != 4) {
            System.out.println("===== MENU DU JOUEUR =====");
            System.out.println("1 - Gagner de l'argent");
            System.out.println("2 - Jouer au Blackjack");
            System.out.println("3 - Voir mon argent");
            System.out.println("4 - Se déconnecter");
            System.out.print("Votre choix : ");

            choix = lireChoix();

            switch (choix) {
                case 1 -> {
                    System.out.println("Vous avez choisi : Gagner de l'argent");
                    System.out.println("Bientôt disponible");
                    System.out.println("Appuyer sur Entrée pour continuer");
                    scanner.nextLine();
                }
                case 2 -> {
                    System.out.println("Vous avez choisi : Jouer au Blackjack");
                    System.out.println("Bientôt disponible");
                    System.out.println("Appuyer sur Entrée pour continuer");
                    scanner.nextLine();
                }
                case 3 -> {
                    System.out.println("Vous avez choisi : Voir mon argent");
                    System.out.println("Bientôt disponible");
                    System.out.println("Appuyer sur Entrée pour continuer");
                    scanner.nextLine();
                }
                case 4 -> {
                    System.out.println("Déconnexion...");
                }
                default -> {
                    System.out.println("Choix invalide : entrez un nombre de 1 à 4.");
                }
            }
        }
    }

    // méthode pour lire le choix de l'utilisateur
    private static int lireChoix() {
        String saisie = scanner.nextLine();

        return convertirChoix(saisie);
    }

    // Renvoie le nombre tapé si la saisie est un nombre ; sinon renvoie -1 (aucun menu n'accepte -1).
    static int convertirChoix(String saisie) {
        try {
            return Integer.parseInt(saisie);
        } catch (NumberFormatException erreur) {
            return -1;
        }
    }
}