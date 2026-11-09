package be.ifapme.bases;

import java.util.List;

// PART B: complete the TODOs. Run CompleteTest after each method.
// In this part, the lists are never empty.
public class Complete {

    // B1. The highest bet.
    //     [10, 50, 20] -> 50
    public static int highestBet(List<Integer> bets) {
        int highest = bets.get(0);
        for (int bet : bets) {
            // bigger than the current best
            if (bet > highest) {
                highest = bet;
            }
        }
        return highest;
    }

    // B2. The lowest balance.
    //     [50, 12, 30] -> 12
    public static int lowestBalance(List<Integer> balances) {
        // start from the first one, not 0
        int lowest = balances.get(0);
        for (int balance : balances) {
            if (balance < lowest) {
                lowest = balance;
            }
        }
        return lowest;
    }

    // B3. The longest pseudo (the first one if two have the same length).
    //     ["Ali", "Justin", "Anna"] -> "Justin"
    //     The 7 lines of the solution are given in ENONCE.txt, in the wrong order.
    public static String longestPseudo(List<String> pseudos) {
        String longest = pseudos.get(0);
        for (String pseudo : pseudos) {
            if (pseudo.length() > longest.length()) {
                longest = pseudo;
            }
        }
        return longest;
    }
}