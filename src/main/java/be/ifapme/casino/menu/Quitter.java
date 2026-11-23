package be.ifapme.casino.menu;

public class Quitter extends EntreeMenu{

    public Quitter(int numero){
        super(numero, "Quitter");
    }

    @Override
    public boolean executer(){
        System.out.println("Au revoir !");
        return false;
    }
}
