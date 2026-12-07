package be.ifapme.casino.blackjack;

import be.ifapme.casino.cartes.Carte;
import be.ifapme.casino.cartes.Hauteur;

import java.util.ArrayList;
import java.util.List;

public class MainDeCartes {
    private final List<Carte> cartes = new ArrayList<>();

    public void ajouter(Carte carte) {
        cartes.add(carte);
    }

    public Carte premiereCarte() {
        return cartes.get(0);
    }

    public int valeur() {
        int total = 0;
        int nombreAs = 0;
        for (Carte carte : cartes) {
            total += carte.getHauteur().getPoints();
            if (carte.getHauteur() == Hauteur.AS) {
                nombreAs++;
            }
        }
        while (total > 21 && nombreAs > 0) {
            total -= 10;
            nombreAs--;
        }
        return total;
    }

    public boolean estBlackjack() {
        return cartes.size() == 2 && valeur() == 21;
    }

    public boolean aDepasse() {
        return valeur() > 21;
    }

    @Override
    public String toString() {
        List<String> noms = new ArrayList<>();
        for (Carte carte : cartes) {
            noms.add(carte.toString());
        }
        return String.join(", ", noms) + " (" + valeur() + ")";
    }
}
