package be.ifapme.bases;

import java.util.List;

// PART A: do NOT run this file before writing your predictions in REPONSES.txt.
public class Predict {

    public static void main(String[] args) {
        List<Integer> chips = List.of(5, 10, 25);

        // Snippet 1
        int total = 0;
        for (int chip : chips) {
            total = total + chip;
        }
        System.out.println("1) " + total);

        // Snippet 2
        int last = 0;
        for (int chip : chips) {
            last = chip;
        }
        System.out.println("2) " + last);

        // Snippet 3
        String text = "";
        for (int chip : chips) {
            text = text + chip + "-";
        }
        System.out.println("3) " + text);

        // Snippet 4
        int balance = 100;
        for (int chip : chips) {
            balance = balance - chip;
        }
        System.out.println("4) " + balance);
    }
}
