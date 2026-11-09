package be.ifapme.bases;

import java.util.ArrayList;
import java.util.List;

// PART A: do NOT run this file before writing your predictions in REPONSES.txt.
public class Predict {

    public static void main(String[] args) {
        List<Integer> results = List.of(5, -10, 20, -3, 0);

        // Snippet 1
        List<Integer> kept1 = new ArrayList<>();
        for (int result : results) {
            if (result > 0) {
                kept1.add(result);
            }
        }
        System.out.println("1) " + kept1);

        // Snippet 2
        List<Integer> kept2 = new ArrayList<>();
        for (int result : results) {
            if (result < 0) {
                kept2.add(result);
            }
        }
        System.out.println("2) " + kept2.size());

        // Snippet 3
        List<String> pseudos = List.of("Ali", "Bob", "Anna", "Justin");
        List<String> kept3 = new ArrayList<>();
        for (String pseudo : pseudos) {
            if (pseudo.length() > 3) {
                kept3.add(pseudo);
            }
        }
        System.out.println("3) " + kept3 + " / la liste de départ : " + pseudos);

        // Snippet 4
        List<Integer> kept4 = new ArrayList<>();
        for (int result : results) {
            kept4.add(result * 2);
        }
        System.out.println("4) " + kept4);
    }
}
