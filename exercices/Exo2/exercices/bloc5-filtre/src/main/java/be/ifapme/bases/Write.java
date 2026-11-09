package be.ifapme.bases;

import java.util.ArrayList;
import java.util.List;

// PART C: write each method from scratch.
// RULE: first write the steps as comments (in French), show them, THEN code.
public class Write {

    // C1. Keep only the pseudos that start with this letter.
    //     ["Ali", "Bob", "Anna"], "A" -> ["Ali", "Anna"]
    public static List<String> pseudosStartingWith(List<String> pseudos, String letter) {
        // new empty list
        List<String> kept = new ArrayList<>();
        for (String pseudo : pseudos) {
            // keep it if it starts with letter
            if (pseudo.startsWith(letter)) {
                kept.add(pseudo);
            }
        }
        return kept;
    }

    // C2. A NEW list where every bet is doubled (the original list does not change).
    //     [10, 5, 20] -> [20, 10, 40]
    //     (No if this time: every element passes, but transformed.)
    public static List<Integer> doubled(List<Integer> bets) {
        List<Integer> kept = new ArrayList<>();
        for (int bet : bets) {
            // add the doubled bet, the original list does not change
            kept.add(bet * 2);
        }
        return kept;
    }

    // C3. The pseudos of the players who still have money (balance > 0).
    //     pseudos and balances go together: balances.get(i) is the balance of pseudos.get(i).
    //     ["Ali", "Bob", "Anna"], [50, 0, 12] -> ["Ali", "Anna"]
    public static List<String> solventPlayers(List<String> pseudos, List<Integer> balances) {
        List<String> kept = new ArrayList<>();
        // loop with index because the 2 lists go together
        for (int i = 0; i < pseudos.size(); i++) {
            // check the balance, keep the pseudo
            if (balances.get(i) > 0) {
                kept.add(pseudos.get(i));
            }
        }
        return kept;
    }
}