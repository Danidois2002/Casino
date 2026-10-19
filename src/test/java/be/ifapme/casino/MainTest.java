package be.ifapme.casino;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void chiffreValide() {
        int resultat = Main.convertirChoix("2");
        assertEquals(2, resultat);
    }

    @Test
    void texteInvalide() {
        int resultat = Main.convertirChoix("abc");
        assertEquals(-1, resultat);
    }

    @Test
    void saisieVide() {
        int resultat = Main.convertirChoix("");
        assertEquals(-1, resultat);
    }

    @Test
    void horsMenu() {
        int resultat = Main.convertirChoix("9");
        assertEquals(9, resultat);
    }
}