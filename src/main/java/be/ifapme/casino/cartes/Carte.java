package be.ifapme.casino.cartes;

public class Carte {
    private final Hauteur hauteur;
    private final Couleur couleur;

    public Carte(Hauteur hauteur, Couleur couleur) {
        this.hauteur = hauteur;
        this.couleur = couleur;
    }

    public Hauteur getHauteur() {
        return hauteur;
    }

    public Couleur getCouleur() {
        return couleur;
    }

    @Override
    public String toString() {
        return hauteur.getNom() + " de " + couleur.getNom();
    }
}
