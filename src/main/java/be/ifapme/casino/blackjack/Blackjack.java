package be.ifapme.casino.blackjack;

import be.ifapme.casino.cartes.Paquet;

public class Blackjack {
    private final Paquet paquet = new Paquet();
    private final MainDeCartes joueur = new MainDeCartes();
    private final MainDeCartes croupier = new MainDeCartes();

    public Blackjack() {
        paquet.melanger();
        joueur.ajouter(paquet.tirer());
        croupier.ajouter(paquet.tirer());
        joueur.ajouter(paquet.tirer());
        croupier.ajouter(paquet.tirer());
    }

    public MainDeCartes getJoueur() {
        return joueur;
    }

    public MainDeCartes getCroupier() {
        return croupier;
    }

    public void joueurTire() {
        joueur.ajouter(paquet.tirer());
    }

    public void croupierJoue() {
        while (croupier.valeur() < 17) {
            croupier.ajouter(paquet.tirer());
        }
    }

    public int gain(int mise) {
        return calculerGain(joueur, croupier, mise);
    }

    static int calculerGain(MainDeCartes joueur, MainDeCartes croupier, int mise) {
        if (joueur.estBlackjack() && croupier.estBlackjack()) {
            return 0;
        }
        if (joueur.estBlackjack()) {
            return mise;
        }
        if (croupier.estBlackjack()) {
            return -mise;
        }
        if (joueur.aDepasse()) {
            return -mise;
        }
        if (croupier.aDepasse() || joueur.valeur() > croupier.valeur()) {
            return mise;
        }
        if (joueur.valeur() < croupier.valeur()) {
            return -mise;
        }
        return 0;
    }

    public static boolean miseValide(int mise, int solde) {
        return mise >= 1 && mise <= solde;
    }
}
