package be.ifapme.casino.comptes;

import java.util.ArrayList;
import java.util.List;

public class Compte {
    private final String login;
    private final String motDePasse;
    private int solde = 100;
    private final List<Partie> historique = new ArrayList<>();

    public Compte(String login, String motDePasse) {
        this.login = login;
        this.motDePasse = motDePasse;
    }

    public String getLogin() {
        return login;
    }

    public int getSolde() {
        return solde;
    }

    public List<Partie> getHistorique() {
        return historique;
    }

    public boolean bonMotDePasse(String motDePasse) {
        return this.motDePasse.equals(motDePasse);
    }

    public void enregistrer(String jeu, int gain) {
        solde += gain;
        historique.add(0, new Partie(jeu, gain));
        if (historique.size() > 5) {
            historique.remove(5);
        }
    }
}
