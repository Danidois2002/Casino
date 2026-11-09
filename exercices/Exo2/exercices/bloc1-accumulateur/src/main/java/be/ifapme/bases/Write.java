package be.ifapme.bases;

import java.util.List;

// PART C: write each method from scratch.
// RULE: first write the steps as comments (in French), show them, THEN code.
public class Write {

    // C1. Balance after a series of games.
    //     start = 50, results = [5, -10, 20] -> 65
    public static int balanceAfter(int start, List<Integer> results) {
        // start from the starting balance
        int balance = start;
        // add each result
        for (int result : results) {
            balance = balance + result;
        }
        return balance;
    }

    // C2. Total of the LOSSES only (the negative results), as a positive number.
    //     [5, -10, 20, -3] -> 13
    public static int totalLosses(List<Integer> results) {
        int total = 0;
        for (int result : results) {
            // only the losses, made positive
            if (result < 0) {
                total = total - result;
            }
        }
        return total;
    }

    // C3. The initials of the players.
    //     ["Justin", "marie", "Ali"] -> "JMA"
    //     Tip: pseudo.charAt(0) gives the first letter,
    //          Character.toUpperCase(letter) puts it in capitals.
    public static String initials(List<String> pseudos) {
        String text = "";
        for (String pseudo : pseudos) {
            // first letter in capitals
            text = text + Character.toUpperCase(pseudo.charAt(0));
        }
        return text;
    }

    // C4. History of the games, one line per result, with its sign.
    //     [5, -10, 0] -> "+5\n-10\n0\n"
    public static String historyText(List<Integer> results) {
        String text = "";
        for (int result : results) {
            // add a + before the wins
            if (result > 0) {
                text = text + "+";
            }
            text = text + result + "\n";
        }
        return text;
    }
}