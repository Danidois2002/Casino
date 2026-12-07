package be.ifapme.casino.cartes;

public enum Hauteur {
    DEUX("2", 2),
    TROIS("3", 3),
    QUATRE("4", 4),
    CINQ("5", 5),
    SIX("6", 6),
    SEPT("7", 7),
    HUIT("8", 8),
    NEUF("9", 9),
    DIX("10", 10),
    VALET("Valet", 10),
    DAME("Dame", 10),
    ROI("Roi", 10),
    AS("As", 11);

    private final String nom;
    private final int points;

    Hauteur(String nom, int points) {
        this.nom = nom;
        this.points = points;
    }

    public String getNom() {
        return nom;
    }

    public int getPoints() {
        return points;
    }
}
