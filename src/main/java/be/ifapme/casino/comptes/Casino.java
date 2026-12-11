package be.ifapme.casino.comptes;

import java.util.HashMap;
import java.util.Map;

public class Casino {
    private final Map<String, Compte> comptes = new HashMap<>();
    private Compte compteConnecte;

    public void creerCompte(String login, String motDePasse) throws LoginDejaPrisException {
        if (comptes.containsKey(login)) {
            throw new LoginDejaPrisException();
        }
        comptes.put(login, new Compte(login, motDePasse));
    }

    public void connecter(String login, String motDePasse) throws ConnexionRefuseeException {
        Compte compte = comptes.get(login);
        if (compte == null || !compte.bonMotDePasse(motDePasse)) {
            throw new ConnexionRefuseeException();
        }
        compteConnecte = compte;
    }

    public Compte getCompteConnecte() {
        return compteConnecte;
    }
}
