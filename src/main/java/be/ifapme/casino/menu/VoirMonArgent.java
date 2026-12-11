package be.ifapme.casino.menu;

import be.ifapme.casino.comptes.Casino;
import be.ifapme.casino.comptes.Compte;
import be.ifapme.casino.comptes.Partie;

public class VoirMonArgent extends EntreeMenu {
    private final Casino casino;

    public VoirMonArgent(int numero, Casino casino) {
        super(numero, "Voir mon argent");
        this.casino = casino;
    }

    @Override
    public boolean executer() {
        Compte compte = casino.getCompteConnecte();
        System.out.println("Votre solde : " + compte.getSolde() + " €");
        System.out.println("Dernières parties :");
        if (compte.getHistorique().isEmpty()) {
            System.out.println("  Aucune partie jouée.");
        }
        for (Partie partie : compte.getHistorique()) {
            System.out.println("  " + partie);
        }
        return true;
    }
}
