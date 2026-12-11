package be.ifapme.casino.comptes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CasinoTest {

    @Test
    void creerPuisConnecter() throws Exception {
        Casino casino = new Casino();
        casino.creerCompte("marie", "secret");
        casino.connecter("marie", "secret");
        assertEquals("marie", casino.getCompteConnecte().getLogin());
    }

    @Test
    void loginDejaPris() throws Exception {
        Casino casino = new Casino();
        casino.creerCompte("marie", "secret");
        assertThrows(LoginDejaPrisException.class, () -> casino.creerCompte("marie", "autre"));
    }

    @Test
    void mauvaisMotDePasseRefuse() throws Exception {
        Casino casino = new Casino();
        casino.creerCompte("marie", "secret");
        assertThrows(ConnexionRefuseeException.class, () -> casino.connecter("marie", "faux"));
    }

    @Test
    void loginInconnuRefuse() {
        Casino casino = new Casino();
        assertThrows(ConnexionRefuseeException.class, () -> casino.connecter("inconnu", "secret"));
    }

    @Test
    void memeMessageSiLoginOuMotDePasseFaux() throws Exception {
        Casino casino = new Casino();
        casino.creerCompte("marie", "secret");
        Exception mauvaisLogin = assertThrows(ConnexionRefuseeException.class, () -> casino.connecter("inconnu", "secret"));
        Exception mauvaisMotDePasse = assertThrows(ConnexionRefuseeException.class, () -> casino.connecter("marie", "faux"));
        assertEquals(mauvaisLogin.getMessage(), mauvaisMotDePasse.getMessage());
    }

    @Test
    void chaqueJoueurASonSolde() throws Exception {
        Casino casino = new Casino();
        casino.creerCompte("marie", "secret");
        casino.creerCompte("paul", "secret");
        casino.connecter("marie", "secret");
        casino.getCompteConnecte().enregistrer("Blackjack", -20);
        casino.connecter("paul", "secret");
        assertEquals(100, casino.getCompteConnecte().getSolde());
    }
}
