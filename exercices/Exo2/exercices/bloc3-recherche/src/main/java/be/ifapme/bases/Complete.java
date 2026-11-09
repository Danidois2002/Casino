package be.ifapme.bases;

import java.util.List;

// PART B: complete the TODOs. Run CompleteTest after each method.
public class Complete {

    // B1. The first bet strictly greater than limit. If there is none: -1.
    //     bets = [5, 20, 50], limit = 10 -> 20
    public static int findFirstBigBet(List<Integer> bets, int limit) {
        for (int bet : bets) {
            if (bet > limit) {
                // found it, stop here
                return bet;
            }
        }
        return -1;
    }

    // B2. Is this pseudo in the list?
    //     ["Ali", "Bob", "Anna"], "Anna" -> true
    public static boolean containsPseudo(List<String> pseudos, String wanted) {
        for (String pseudo : pseudos) {
            if (pseudo.equals(wanted)) {
                return true;
            }
        }
        // not found only after checking the whole list
        return false;
    }

    // B3. The POSITION (index) of a card in the hand. If it is not there: -1.
    //     ["Roi", "As", "Dame"], "As" -> 1
    //     The 6 lines of the solution are given in ENONCE.txt, in the wrong order.
    public static int indexOfCard(List<String> cards, String wanted) {
        for (int i = 0; i < cards.size(); i++) {
            if (cards.get(i).equals(wanted)) {
                return i;
            }
        }
        return -1;
    }
}