package be.ifapme.casino.comptes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CompteTest {

    @Test
    void nouveauCompteA100Euros() {
        assertEquals(100, new Compte("marie", "secret").getSolde());
    }

    @Test
    void bonMotDePasse() {
        Compte compte = new Compte("marie", "secret");
        assertTrue(compte.bonMotDePasse("secret"));
        assertFalse(compte.bonMotDePasse("autre"));
    }

    @Test
    void enregistrerChangeLeSolde() {
        Compte compte = new Compte("marie", "secret");
        compte.enregistrer("Blackjack", -20);
        compte.enregistrer("Blackjack", 5);
        assertEquals(85, compte.getSolde());
    }

    @Test
    void partieLaPlusRecenteEnHaut() {
        Compte compte = new Compte("marie", "secret");
        compte.enregistrer("Blackjack", -20);
        compte.enregistrer("Blackjack", 5);
        assertEquals(5, compte.getHistorique().get(0).getGain());
        assertEquals(-20, compte.getHistorique().get(1).getGain());
    }

    @Test
    void historiqueGardeLes5Dernieres() {
        Compte compte = new Compte("marie", "secret");
        for (int i = 1; i <= 7; i++) {
            compte.enregistrer("Blackjack", i);
        }
        assertEquals(5, compte.getHistorique().size());
        assertEquals(7, compte.getHistorique().get(0).getGain());
        assertEquals(3, compte.getHistorique().get(4).getGain());
    }

    @Test
    void affichageDUnePartie() {
        assertEquals("Blackjack       -20 €", new Partie("Blackjack", -20).toString());
        assertEquals("Blackjack       +5 €", new Partie("Blackjack", 5).toString());
    }
}
