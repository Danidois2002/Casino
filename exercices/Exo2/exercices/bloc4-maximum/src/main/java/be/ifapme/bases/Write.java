package be.ifapme.bases;

import java.util.List;

// PART C: write each method from scratch.
// RULE: first write the steps as comments (in French), show them, THEN code.
public class Write {

    // C1. The worst result of the evening. The list is never empty.
    //     [5, -10, 20, -3] -> -10
    public static int worstResult(List<Integer> results) {
        int worst = results.get(0);
        for (int result : results) {
            // smaller than the current worst
            if (result < worst) {
                worst = result;
            }
        }
        return worst;
    }

    // C2. The highest bet, or 0 if there is no bet at all.
    //     [10, 50, 20] -> 50      [] -> 0
    public static int highestBetOrZero(List<Integer> bets) {
        // empty list: get(0) would crash
        if (bets.isEmpty()) {
            return 0;
        }
        int highest = bets.get(0);
        for (int bet : bets) {
            if (bet > highest) {
                highest = bet;
            }
        }
        return highest;
    }

    // C3. The gap between the best and the worst result (best - worst).
    //     The list is never empty.
    //     [5, -10, 20] -> 30
    //     Tip: one loop is enough, with TWO variables.
    public static int gap(List<Integer> results) {
        int best = results.get(0);
        int worst = results.get(0);
        for (int result : results) {
            if (result > best) {
                best = result;
            }
            if (result < worst) {
                worst = result;
            }
        }
        return best - worst;
    }

    // C4. The pseudo of the player with the best score.
    //     pseudos and scores go together: scores.get(i) is the score of pseudos.get(i).
    //     ["Ali", "Bob", "Anna"], [12, 40, 7] -> "Bob"
    //     The lists are never empty.
    //     Tip: look for the POSITION of the best score (snippet 4 of part A).
    public static String bestPlayer(List<String> pseudos, List<Integer> scores) {
        // position of the best score
        int bestIndex = 0;
        for (int i = 0; i < scores.size(); i++) {
            if (scores.get(i) > scores.get(bestIndex)) {
                bestIndex = i;
            }
        }
        // pseudo at the same position
        return pseudos.get(bestIndex);
    }
}