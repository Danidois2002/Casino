package be.ifapme.casino.menu;

import be.ifapme.casino.comptes.Casino;
import be.ifapme.casino.comptes.LoginDejaPrisException;

import java.util.Scanner;

public class CreerCompte extends EntreeMenu {
    private final Casino casino;
    private final Scanner scanner;

    public CreerCompte(int numero, Casino casino, Scanner scanner) {
        super(numero, "Créer un compte");
        this.casino = casino;
        this.scanner = scanner;
    }

    @Override
    public boolean executer() {
        System.out.print("Login : ");
        String login = scanner.nextLine();
        System.out.print("Mot de passe : ");
        String motDePasse = scanner.nextLine();
        try {
            casino.creerCompte(login, motDePasse);
            System.out.println("Compte créé, vous avez 100 €.");
        } catch (LoginDejaPrisException erreur) {
            System.out.println(erreur.getMessage());
        }
        return true;
    }
}
