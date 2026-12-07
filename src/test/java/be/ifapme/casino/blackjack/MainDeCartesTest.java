package be.ifapme.casino.blackjack;

import be.ifapme.casino.cartes.Carte;
import be.ifapme.casino.cartes.Couleur;
import be.ifapme.casino.cartes.Hauteur;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainDeCartesTest {

    static MainDeCartes main(Hauteur... hauteurs) {
        MainDeCartes main = new MainDeCartes();
        for (Hauteur hauteur : hauteurs) {
            main.ajouter(new Carte(hauteur, Couleur.PIQUE));
        }
        return main;
    }

    @Test
    void valeurDeChiffres() {
        assertEquals(16, main(Hauteur.SEPT, Hauteur.NEUF).valeur());
    }

    @Test
    void figuresValent10() {
        assertEquals(20, main(Hauteur.ROI, Hauteur.DAME).valeur());
    }

    @Test
    void asVaut11() {
        assertEquals(20, main(Hauteur.AS, Hauteur.NEUF).valeur());
    }

    @Test
    void asPasseA1SiOnDepasse() {
        assertEquals(15, main(Hauteur.AS, Hauteur.NEUF, Hauteur.CINQ).valeur());
    }

    @Test
    void deuxAsFont12() {
        assertEquals(12, main(Hauteur.AS, Hauteur.AS).valeur());
    }

    @Test
    void asEtFigureFontBlackjack() {
        assertTrue(main(Hauteur.AS, Hauteur.ROI).estBlackjack());
    }

    @Test
    void vingtEtUnEnTroisCartesNestPasBlackjack() {
        MainDeCartes main = main(Hauteur.SEPT, Hauteur.SEPT, Hauteur.SEPT);
        assertEquals(21, main.valeur());
        assertFalse(main.estBlackjack());
    }

    @Test
    void plusDe21aDepasse() {
        assertTrue(main(Hauteur.ROI, Hauteur.DAME, Hauteur.DEUX).aDepasse());
    }
}
