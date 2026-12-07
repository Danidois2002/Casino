package be.ifapme.casino.cartes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarteTest {

    @Test
    void affichageFigure() {
        assertEquals("Dame de cœur", new Carte(Hauteur.DAME, Couleur.COEUR).toString());
    }

    @Test
    void affichageChiffre() {
        assertEquals("7 de pique", new Carte(Hauteur.SEPT, Couleur.PIQUE).toString());
    }

    @Test
    void ordreDesHauteurs() {
        Hauteur[] hauteurs = Hauteur.values();
        assertEquals(13, hauteurs.length);
        assertEquals(Hauteur.DEUX, hauteurs[0]);
        assertEquals(Hauteur.AS, hauteurs[12]);
        assertTrue(Hauteur.DIX.compareTo(Hauteur.VALET) < 0);
        assertTrue(Hauteur.ROI.compareTo(Hauteur.AS) < 0);
    }
}
