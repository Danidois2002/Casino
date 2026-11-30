package be.ifapme.casino.menu;

import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class MenuTest {

    @Test
    void convertirChoixNombre() {
        assertEquals(2, Menu.convertirChoix("2"));
    }

    @Test
    void convertirChoixTexte() {
        assertEquals(-1, Menu.convertirChoix("abc"));
    }

    @Test
    void convertirChoixVide() {
        assertEquals(-1, Menu.convertirChoix(""));
    }

    @Test
    void trouverEntreeExistante() {
        Menu menu = new Menu("TEST", new Scanner(""));
        Quitter quitter = new Quitter(3);
        menu.ajouter(quitter);
        assertSame(quitter, menu.trouver(3));
    }

    @Test
    void trouverEntreeInconnue() {
        Menu menu = new Menu("TEST", new Scanner(""));
        menu.ajouter(new Quitter(3));
        assertNull(menu.trouver(9));
    }
}