package be.ifapme.bases;

import java.util.List;

// PART C: write each method from scratch.
// RULE: first write the steps as comments (in French), show them, THEN code.
public class Write {

    // C1. How many players are broke (balance 0 or less)?
    //     [50, 0, 12, -5] -> 2
    public static int countBroke(List<Integer> balances) {
        int count = 0;
        for (int balance : balances) {
            // broke = 0 or less
            if (balance <= 0) {
                count++;
            }
        }
        return count;
    }

    // C2. How many pseudos have at least minLength letters?
    //     ["Ali", "Justin", "Anna"], minLength = 4 -> 2
    //     Tip: pseudo.length() gives the number of letters.
    public static int countLongPseudos(List<String> pseudos, int minLength) {
        int count = 0;
        for (String pseudo : pseudos) {
            // long enough
            if (pseudo.length() >= minLength) {
                count++;
            }
        }
        return count;
    }

    // C3. How many aces in the hand? A card looks like "As de Pique".
    //     ["As de Pique", "Roi de Coeur", "As de Trèfle"] -> 2
    //     Tip: card.startsWith("As") is true if the text begins with "As".
    public static int countAces(List<String> cards) {
        int count = 0;
        for (String card : cards) {
            // an ace starts with "As"
            if (card.startsWith("As")) {
                count++;
            }
        }
        return count;
    }

    // C4. Percentage of games won (result strictly positive), rounded down.
    //     [5, -10, 20] -> 66   (2 wins out of 3 games)
    //     No game -> 0
    //     Tip: count first, compute AFTER the loop. Watch out: 2 / 3 = 0 in int!
    public static int winPercentage(List<Integer> results) {
        // no game: return 0 to avoid dividing by 0
        if (results.isEmpty()) {
            return 0;
        }
        int wins = 0;
        for (int result : results) {
            if (result > 0) {
                wins++;
            }
        }
        // multiply by 100 first, otherwise 2 / 3 = 0
        return wins * 100 / results.size();
    }
}