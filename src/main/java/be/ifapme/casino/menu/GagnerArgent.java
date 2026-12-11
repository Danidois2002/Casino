package be.ifapme.casino.menu;

import be.ifapme.casino.comptes.Casino;
import be.ifapme.casino.comptes.Compte;
import be.ifapme.casino.plusgrand.Pari;
import be.ifapme.casino.plusgrand.PlusGrand;

import java.util.Scanner;

public class GagnerArgent extends EntreeMenu {
    private final Casino casino;
    private final Scanner scanner;

    public GagnerArgent(int numero, Casino casino, Scanner scanner) {
        super(numero, "Gagner de l'argent (Plus grand ?)");
        this.casino = casino;
        this.scanner = scanner;
    }

    @Override
    public boolean executer() {
        Compte compte = casino.getCompteConnecte();
        PlusGrand partie = new PlusGrand();
        System.out.println("Carte retournée : " + partie.getPremiere());

        Pari pari = demanderPari();
        System.out.println("Carte suivante : " + partie.getSuivante());

        int gain = partie.gain(pari);
        compte.enregistrer("Plus grand ?", gain);
        if (gain > 0) {
            System.out.println("Gagné ! +" + gain + " €");
        } else {
            System.out.println("Perdu, vous ne gagnez rien.");
        }
        System.out.println("Votre solde : " + compte.getSolde() + " €");
        return true;
    }

    private Pari demanderPari() {
        while (true) {
            System.out.print("La carte suivante sera : 1 - Plus petite, 2 - Égale, 3 - Plus grande : ");
            String choix = scanner.nextLine();
            if (choix.equals("1")) {
                return Pari.PLUS_PETITE;
            }
            if (choix.equals("2")) {
                return Pari.EGALE;
            }
            if (choix.equals("3")) {
                return Pari.PLUS_GRANDE;
            }
            System.out.println("Choix invalide.");
        }
    }
}
