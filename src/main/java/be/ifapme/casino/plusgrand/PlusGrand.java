package be.ifapme.casino.plusgrand;

import be.ifapme.casino.cartes.Carte;
import be.ifapme.casino.cartes.Paquet;

public class PlusGrand {
    private final Paquet paquet = new Paquet();
    private final Carte premiere;
    private final Carte suivante;

    public PlusGrand() {
        paquet.melanger();
        premiere = paquet.tirer();
        suivante = paquet.tirer();
    }

    public Carte getPremiere() {
        return premiere;
    }

    public Carte getSuivante() {
        return suivante;
    }

    public int gain(Pari pari) {
        return calculerGain(premiere, suivante, pari);
    }

    static int calculerGain(Carte premiere, Carte suivante, Pari pari) {
        int comparaison = suivante.getHauteur().compareTo(premiere.getHauteur());
        if (pari == Pari.EGALE && comparaison == 0) {
            return 50;
        }
        if (pari == Pari.PLUS_GRANDE && comparaison > 0) {
            return 5;
        }
        if (pari == Pari.PLUS_PETITE && comparaison < 0) {
            return 5;
        }
        return 0;
    }
}
