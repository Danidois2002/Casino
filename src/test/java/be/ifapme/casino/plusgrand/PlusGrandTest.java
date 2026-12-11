package be.ifapme.casino.plusgrand;

import be.ifapme.casino.cartes.Carte;
import be.ifapme.casino.cartes.Couleur;
import be.ifapme.casino.cartes.Hauteur;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlusGrandTest {

    static Carte carte(Hauteur hauteur) {
        return new Carte(hauteur, Couleur.PIQUE);
    }

    @Test
    void plusGrandeCorrecteRapporte5() {
        assertEquals(5, PlusGrand.calculerGain(carte(Hauteur.SEPT), carte(Hauteur.ROI), Pari.PLUS_GRANDE));
    }

    @Test
    void plusPetiteCorrecteRapporte5() {
        assertEquals(5, PlusGrand.calculerGain(carte(Hauteur.SEPT), carte(Hauteur.DEUX), Pari.PLUS_PETITE));
    }

    @Test
    void egaleCorrecteRapporte50() {
        assertEquals(50, PlusGrand.calculerGain(carte(Hauteur.SEPT), carte(Hauteur.SEPT), Pari.EGALE));
    }

    @Test
    void pariFauxRapporteRien() {
        assertEquals(0, PlusGrand.calculerGain(carte(Hauteur.SEPT), carte(Hauteur.ROI), Pari.PLUS_PETITE));
        assertEquals(0, PlusGrand.calculerGain(carte(Hauteur.SEPT), carte(Hauteur.ROI), Pari.EGALE));
    }

    @Test
    void egaliteMaisPariPlusGrandeRapporteRien() {
        assertEquals(0, PlusGrand.calculerGain(carte(Hauteur.SEPT), carte(Hauteur.SEPT), Pari.PLUS_GRANDE));
    }

    @Test
    void asPlusGrandQueRoi() {
        assertEquals(5, PlusGrand.calculerGain(carte(Hauteur.ROI), carte(Hauteur.AS), Pari.PLUS_GRANDE));
    }
}
