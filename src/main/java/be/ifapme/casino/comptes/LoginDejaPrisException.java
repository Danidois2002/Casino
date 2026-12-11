package be.ifapme.casino.comptes;

public class LoginDejaPrisException extends Exception {

    public LoginDejaPrisException() {
        super("Ce login est déjà utilisé.");
    }
}
