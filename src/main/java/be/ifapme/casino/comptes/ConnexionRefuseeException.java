package be.ifapme.casino.comptes;

public class ConnexionRefuseeException extends Exception {

    public ConnexionRefuseeException() {
        super("Login ou mot de passe incorrect.");
    }
}
