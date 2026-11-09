package be.ifapme.bases;

import java.util.List;

// PART C: write each method from scratch.
// RULE: first write the steps as comments (in French), show them, THEN code.
public class Write {

    // C1. The first loss (first negative result). If there is no loss: 0.
    //     [5, -10, 20, -3] -> -10
    public static int findFirstLoss(List<Integer> results) {
        for (int result : results) {
            // first negative one: return it
            if (result < 0) {
                return result;
            }
        }
        // no loss found
        return 0;
    }

    // C2. Is this pseudo in the list, WITHOUT caring about capitals?
    //     ["Ali", "Bob"], "bob" -> true
    //     Tip: a.equalsIgnoreCase(b)
    public static boolean containsIgnoringCase(List<String> pseudos, String wanted) {
        for (String pseudo : pseudos) {
            if (pseudo.equalsIgnoreCase(wanted)) {
                return true;
            }
        }
        return false;
    }

    // C3. The first pseudo that starts with this letter. If there is none: null.
    //     ["Ali", "Bob", "Bea"], "B" -> "Bob"
    public static String findPseudoStartingWith(List<String> pseudos, String letter) {
        for (String pseudo : pseudos) {
            if (pseudo.startsWith(letter)) {
                return pseudo;
            }
        }
        return null;
    }

    // C4. Are ALL the results positive or zero (no loss at all)?
    //     [5, 0, 20] -> true      [5, -1, 20] -> false      [] -> true
    //     Tip: to prove "all", look for ONE that breaks the rule.
    public static boolean noLoss(List<Integer> results) {
        for (int result : results) {
            // one loss is enough to say false
            if (result < 0) {
                return false;
            }
        }
        // no loss found in the whole list
        return true;
    }
}