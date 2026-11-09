package be.ifapme.bases;

import java.util.ArrayList;
import java.util.List;

// PART B: complete the TODOs. Run CompleteTest after each method.
public class Complete {

    // B1. Keep only the chips worth at least min.
    //     chips = [5, 10, 25, 1], min = 10 -> [10, 25]
    public static List<Integer> chipsAtLeast(List<Integer> chips, int min) {
        List<Integer> kept = new ArrayList<>();
        for (int chip : chips) {
            if (chip >= min) {
                // put it in the new list
                kept.add(chip);
            }
        }
        return kept;
    }

    // B2. Keep only the losses (strictly negative results).
    //     [5, -10, 20, -3] -> [-10, -3]
    public static List<Integer> losses(List<Integer> results) {
        List<Integer> kept = new ArrayList<>();
        for (int result : results) {
            if (result < 0) {
                kept.add(result);
            }
        }
        // return the new list, not the original one
        return kept;
    }

    // B3. Keep only the red cards. A card looks like "7 Coeur" or "Roi Pique".
    //     ["7 Coeur", "Roi Pique", "As Carreau"] -> ["7 Coeur", "As Carreau"]
    //     The 7 lines of the solution are given in ENONCE.txt, in the wrong order.
    public static List<String> redCards(List<String> cards) {
        List<String> kept = new ArrayList<>();
        for (String card : cards) {
            if (card.endsWith("Coeur") || card.endsWith("Carreau")) {
                kept.add(card);
            }
        }
        return kept;
    }
}