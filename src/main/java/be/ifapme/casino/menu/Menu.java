package be.ifapme.casino.menu;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private final String titre;
    private final Scanner scanner;
    private final List<EntreeMenu> entrees = new ArrayList<>();

    public Menu(String titre, Scanner scanner) {
        this.titre = titre;
        this.scanner = scanner;
    }

    public void ajouter(EntreeMenu entree) {
        entrees.add(entree);
    }

    public void lancer() {
        boolean continuer = true;
        while (continuer) {
            System.out.println("===== " + titre + " =====");
            for (EntreeMenu entree : entrees) {
                System.out.println(entree.getNumero() + " - " + entree.getLibelle());
            }
            System.out.print("Votre choix : ");

            EntreeMenu choisie = trouver(convertirChoix(scanner.nextLine()));
            if (choisie == null) {
                System.out.println("Choix invalide.");
            } else {
                continuer = choisie.executer();
            }
        }
    }

    // Cherche l'entrée qui porte ce numéro, ou null si aucune.
    EntreeMenu trouver(int numero) {
        for (EntreeMenu entree : entrees) {
            if (entree.getNumero() == numero) {
                return entree;
            }
        }
        return null;
    }

    // Renvoie le nombre tapé, ou -1 si la saisie n'est pas un nombre.
    static int convertirChoix(String saisie) {
        try {
            return Integer.parseInt(saisie);
        } catch (NumberFormatException erreur) {
            return -1;
        }
    }
}