package be.ifapme.casino.blackjack;

import be.ifapme.casino.cartes.Hauteur;
import org.junit.jupiter.api.Test;

import static be.ifapme.casino.blackjack.MainDeCartesTest.main;
import static org.junit.jupiter.api.Assertions.*;

class BlackjackTest {

    @Test
    void miseValide() {
        assertTrue(Blackjack.miseValide(1, 100));
        assertTrue(Blackjack.miseValide(100, 100));
    }

    @Test
    void miseInvalide() {
        assertFalse(Blackjack.miseValide(0, 100));
        assertFalse(Blackjack.miseValide(101, 100));
        assertFalse(Blackjack.miseValide(-1, 100));
    }

    @Test
    void joueurPlusHautGagne() {
        assertEquals(20, Blackjack.calculerGain(main(Hauteur.ROI, Hauteur.DIX), main(Hauteur.ROI, Hauteur.HUIT), 20));
    }

    @Test
    void croupierPlusHautGagne() {
        assertEquals(-20, Blackjack.calculerGain(main(Hauteur.ROI, Hauteur.HUIT), main(Hauteur.ROI, Hauteur.DIX), 20));
    }

    @Test
    void egalite() {
        assertEquals(0, Blackjack.calculerGain(main(Hauteur.ROI, Hauteur.NEUF), main(Hauteur.DAME, Hauteur.NEUF), 20));
    }

    @Test
    void joueurQuiDepassePerd() {
        assertEquals(-20, Blackjack.calculerGain(main(Hauteur.ROI, Hauteur.DAME, Hauteur.DEUX), main(Hauteur.ROI, Hauteur.SEPT), 20));
    }

    @Test
    void croupierQuiDepassePerd() {
        assertEquals(20, Blackjack.calculerGain(main(Hauteur.ROI, Hauteur.SEPT), main(Hauteur.ROI, Hauteur.SIX, Hauteur.SIX), 20));
    }

    @Test
    void blackjackDuJoueurGagne() {
        assertEquals(20, Blackjack.calculerGain(main(Hauteur.AS, Hauteur.ROI), main(Hauteur.SEPT, Hauteur.SEPT, Hauteur.SEPT), 20));
    }

    @Test
    void blackjackDuCroupierGagne() {
        assertEquals(-20, Blackjack.calculerGain(main(Hauteur.SEPT, Hauteur.SEPT, Hauteur.SEPT), main(Hauteur.AS, Hauteur.ROI), 20));
    }

    @Test
    void deuxBlackjacksFontEgalite() {
        assertEquals(0, Blackjack.calculerGain(main(Hauteur.AS, Hauteur.ROI), main(Hauteur.AS, Hauteur.DAME), 20));
    }
}
