package be.ifapme.bases;

import java.util.List;

// PART A: do NOT run this file before writing your predictions in REPONSES.txt.
public class Predict {

    public static void main(String[] args) {
        List<Integer> chips = List.of(5, 10, 25, 10);

        // Snippet 1
        int count1 = 0;
        for (int chip : chips) {
            if (chip == 10) {
                count1++;
            }
        }
        System.out.println("1) " + count1);

        // Snippet 2
        int count2 = 0;
        for (int chip : chips) {
            if (chip > 5) {
                count2++;
            }
        }
        System.out.println("2) " + count2);

        // Snippet 3
        int count3 = 0;
        for (int chip : chips) {
            if (chip >= 10) {
                count3 = count3 + chip;
            }
        }
        System.out.println("3) " + count3);

        // Snippet 4
        int count4 = 0;
        for (int chip : chips) {
            if (chip == 25) {
                System.out.println("   un jeton de 25 !");
            }
            count4++;
        }
        System.out.println("4) " + count4);
    }
}
