package be.ifapme.bases;

import java.util.List;

// PART B: complete the TODOs. Run CompleteTest after each method.
public class Complete {

    // B1. Total value of the chips on the table.
    //     [5, 10, 25] -> 40
    public static int totalChips(List<Integer> chips) {
        int total = 0;
        for (int chip : chips) {
            // add each chip
            total = total + chip;
        }
        return total;
    }

    // B2. All multipliers multiplied together (x2 then x3 = x6).
    //     [2, 3] -> 6   |   empty list -> 1 (no multiplier = x1)
    public static int totalMultiplier(List<Integer> multipliers) {
        // start at 1 because 0 times anything = 0
        int result = 1;
        for (int multiplier : multipliers) {
            result = result * multiplier;
        }
        return result;
    }

    // B3. The cards as text, each one between brackets.
    //     ["As", "Roi", "Dame"] -> "[As][Roi][Dame]"
    //     The 5 lines of the solution are given in ENONCE.txt, in the wrong order.
    public static String cardsText(List<String> cards) {
        String text = "";
        for (String card : cards) {
            // put each card between brackets
            text = text + "[" + card + "]";
        }
        return text;
    }
}