package be.ifapme.casino.cartes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Paquet {
    private final List<Carte> cartes = new ArrayList<>();

    public Paquet() {
        for (Couleur couleur : Couleur.values()) {
            for (Hauteur hauteur : Hauteur.values()) {
                cartes.add(new Carte(hauteur, couleur));
            }
        }
    }

    public void melanger() {
        Collections.shuffle(cartes);
    }

    public Carte tirer() {
        return cartes.remove(0);
    }

    public int taille() {
        return cartes.size();
    }
}
