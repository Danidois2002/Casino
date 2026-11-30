package be.ifapme.casino.menu;

import java.util.Scanner;

public class BientotDisponible extends EntreeMenu {
    private final Scanner scanner;

    public BientotDisponible(int numero, String libelle, Scanner scanner) {
        super(numero, libelle);
        this.scanner = scanner;
    }

    @Override
    public boolean executer() {
        System.out.println("Vous avez choisi : " + getLibelle());
        System.out.println("Bientôt disponible");
        System.out.println("Appuyer sur Entrée pour continuer");
        scanner.nextLine();
        return true;
    }
}