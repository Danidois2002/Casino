package be.ifapme.casino.comptes;

public class Partie {
    private final String jeu;
    private final int gain;

    public Partie(String jeu, int gain) {
        this.jeu = jeu;
        this.gain = gain;
    }

    public String getJeu() {
        return jeu;
    }

    public int getGain() {
        return gain;
    }

    @Override
    public String toString() {
        return String.format("%-15s %+d €", jeu, gain);
    }
}
