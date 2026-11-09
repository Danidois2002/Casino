package be.ifapme.bases;

import java.util.List;

// PART A: do NOT run this file before writing your predictions in REPONSES.txt.
public class Predict {

    // Snippet 1
    static String firstStartingWithA(List<String> pseudos) {
        for (String pseudo : pseudos) {
            if (pseudo.startsWith("A")) {
                return pseudo;
            }
        }
        return null;
    }

    // Snippet 2
    static String lastStartingWithB(List<String> pseudos) {
        String found = null;
        for (String pseudo : pseudos) {
            if (pseudo.startsWith("B")) {
                found = pseudo;
            }
        }
        return found;
    }

    // Snippet 3
    static boolean containsBob(List<String> pseudos) {
        for (String pseudo : pseudos) {
            if (pseudo.equals("Bob")) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        List<String> pseudos = List.of("Ali", "Bob", "Anna", "Bea");

        System.out.println("1) " + firstStartingWithA(pseudos));
        System.out.println("2) " + lastStartingWithB(pseudos));
        System.out.println("3) " + containsBob(pseudos));
        System.out.println("4) " + firstStartingWithA(List.of("Bob", "Bea")));
    }
}
