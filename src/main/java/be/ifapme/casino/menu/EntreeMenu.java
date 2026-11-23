package be.ifapme.casino.menu;

public abstract class EntreeMenu {
    private final int numero;
    private final String libelle;

    protected EntreeMenu(int numero, String libelle) {
        this.numero = numero;
        this.libelle = libelle;
    }

    public int getNumero(){
        return numero;
    }

    public String getLibelle(){
        return libelle;
    }

    // Fait l'action de l'entrée. Renvoie false si le menu doit s'arrêter.
    public abstract boolean executer();
}
