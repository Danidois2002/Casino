package be.ifapme.casino;

import be.ifapme.casino.comptes.Casino;
import be.ifapme.casino.menu.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Casino casino = new Casino();

        Menu menuJoueur = new Menu("MENU DU JOUEUR", scanner);
        menuJoueur.ajouter(new GagnerArgent(1, casino, scanner));
        menuJoueur.ajouter(new JouerBlackjack(2, casino, scanner));
        menuJoueur.ajouter(new VoirMonArgent(3, casino));
        menuJoueur.ajouter(new SeDeconnecter(4));

        Menu accueil = new Menu("CASINO IFAPME", scanner);
        accueil.ajouter(new SeConnecter(1, casino, menuJoueur, scanner));
        accueil.ajouter(new CreerCompte(2, casino, scanner));
        accueil.ajouter(new Quitter(3));

        accueil.lancer();
    }
}