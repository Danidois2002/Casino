package be.ifapme.bases;

import java.util.List;

// BLOC 6 ★: no schema is given. For each method:
//   1. write in REPONSES.txt (part B) which schemas you need, and in which order;
//   2. write the steps as comments (in French) in the method;
//   3. show them to the trainer, THEN code.
public class Write {

    // C1. The average bet, rounded down. No bet: 0.
    //     [10, 5, 20] -> 11       (35 / 3)
    public static int averageBet(List<Integer> bets) {
        return -1;
    }

    // C2. How many scores are strictly ABOVE the average score?
    //     [10, 20, 30, 40] -> 2   (the average is 25: 30 and 40 are above)
    //     No score: 0.
    public static int countAboveAverage(List<Integer> scores) {
        return -1;
    }

    // C3. Among the players who played at least one game, the pseudo of the richest one.
    //     The 3 lists go together: position i = the same player.
    //     pseudos     ["Ali", "Bob", "Anna"]
    //     balances    [ 500,   80,    120 ]
    //     gamesPlayed [  0,     3,     5  ]   -> "Anna"   (Ali is richer, but never played)
    //     Nobody played: null.
    public static String richestActivePlayer(List<String> pseudos, List<Integer> balances,
                                             List<Integer> gamesPlayed) {
        return "?";
    }
}
