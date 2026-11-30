package be.ifapme.casino.menu;

public class SeConnecter extends EntreeMenu {
    private final Menu menuJoueur;

    public SeConnecter(int numero, Menu menuJoueur) {
        super(numero, "Se connecter");
        this.menuJoueur = menuJoueur;
    }

    @Override
    public boolean executer() {
        menuJoueur.lancer();
        return true;
    }
}