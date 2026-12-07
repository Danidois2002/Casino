package be.ifapme.casino.cartes;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class PaquetTest {

    @Test
    void paquetNeufA52Cartes() {
        assertEquals(52, new Paquet().taille());
    }

    @Test
    void cartesToutesDifferentes() {
        Paquet paquet = new Paquet();
        Set<String> cartes = new HashSet<>();
        for (int i = 0; i < 52; i++) {
            cartes.add(paquet.tirer().toString());
        }
        assertEquals(52, cartes.size());
    }

    @Test
    void tirerEnleveUneCarte() {
        Paquet paquet = new Paquet();
        paquet.tirer();
        assertEquals(51, paquet.taille());
    }

    @Test
    void melangerGardeLes52Cartes() {
        Paquet paquet = new Paquet();
        paquet.melanger();
        assertEquals(52, paquet.taille());
    }
}
