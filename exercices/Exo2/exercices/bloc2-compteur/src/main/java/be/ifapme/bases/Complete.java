package be.ifapme.bases;

import java.util.List;

// PART B: complete the TODOs. Run CompleteTest after each method.
public class Complete {

    // B1. How many chips have exactly this value?
    //     chips = [5, 10, 25, 10], value = 10 -> 2
    public static int countChips(List<Integer> chips, int value) {
        int count = 0;
        for (int chip : chips) {
            // same value as the one we want
            if (chip == value) {
                count++;
            }
        }
        return count;
    }

    // B2. How many games were won (result strictly positive)?
    //     [5, -10, 20, 0] -> 2
    public static int countWins(List<Integer> results) {
        int count = 0;
        for (int result : results) {
            if (result > 0) {
                // count the game, not the money won
                count++;
            }
        }
        return count;
    }

    // B3. How many red cards (Coeur or Carreau)?
    //     ["Coeur", "Pique", "Carreau", "Coeur"] -> 3
    //     The 7 lines of the solution are given in ENONCE.txt, in the wrong order.
    public static int countRedCards(List<String> suits) {
        int count = 0;
        for (String suit : suits) {
            // red = Coeur or Carreau
            if (suit.equals("Coeur") || suit.equals("Carreau")) {
                count++;
            }
        }
        return count;
    }
}