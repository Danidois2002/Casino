package be.ifapme.casino.menu;

public class SeDeconnecter extends EntreeMenu {

    public SeDeconnecter(int numero) {
        super(numero, "Se déconnecter");
    }

    @Override
    public boolean executer(){
        System.out.println("Déconnexion...");
        return false;
    }
}
