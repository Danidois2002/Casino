package be.ifapme.casino.cartes;

public enum Couleur {
    PIQUE("pique"),
    COEUR("cœur"),
    CARREAU("carreau"),
    TREFLE("trèfle");

    private final String nom;

    Couleur(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }
}