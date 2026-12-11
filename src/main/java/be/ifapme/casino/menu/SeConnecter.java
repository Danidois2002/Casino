package be.ifapme.casino.menu;

import be.ifapme.casino.comptes.Casino;
import be.ifapme.casino.comptes.ConnexionRefuseeException;

import java.util.Scanner;

public class SeConnecter extends EntreeMenu {
    private final Casino casino;
    private final Menu menuJoueur;
    private final Scanner scanner;

    public SeConnecter(int numero, Casino casino, Menu menuJoueur, Scanner scanner) {
        super(numero, "Se connecter");
        this.casino = casino;
        this.menuJoueur = menuJoueur;
        this.scanner = scanner;
    }

    @Override
    public boolean executer() {
        System.out.print("Login : ");
        String login = scanner.nextLine();
        System.out.print("Mot de passe : ");
        String motDePasse = scanner.nextLine();
        try {
            casino.connecter(login, motDePasse);
            menuJoueur.lancer();
        } catch (ConnexionRefuseeException erreur) {
            System.out.println(erreur.getMessage());
        }
        return true;
    }
}
