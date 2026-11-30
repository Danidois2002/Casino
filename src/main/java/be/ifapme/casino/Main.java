package be.ifapme.casino;

import be.ifapme.casino.menu.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Menu menuJoueur = new Menu("MENU DU JOUEUR", scanner);
        menuJoueur.ajouter(new BientotDisponible(1, "Gagner de l'argent", scanner));
        menuJoueur.ajouter(new BientotDisponible(2, "Jouer au Blackjack", scanner));
        menuJoueur.ajouter(new BientotDisponible(3, "Voir mon argent", scanner));
        menuJoueur.ajouter(new SeDeconnecter(4));

        Menu accueil = new Menu("CASINO IFAPME", scanner);
        accueil.ajouter(new SeConnecter(1, menuJoueur));
        accueil.ajouter(new BientotDisponible(2, "Créer un compte", scanner));
        accueil.ajouter(new Quitter(3));

        accueil.lancer();
    }
}