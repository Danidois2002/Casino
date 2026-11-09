package be.ifapme.bases;

import java.util.List;

// LIVE DEMO: the trainer writes this method in front of the class.
public class LiveDemo {

    // The croupier wants the total of the bets on the table.
    //     [10, 5, 20] -> 35
    public static int totalBets(List<Integer> bets) {
        int total = 0;
        for (int bet : bets) {
            // add each bet
            total = total + bet;
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println("Attendu 35 : " + totalBets(List.of(10, 5, 20)));
        System.out.println("Attendu 0  : " + totalBets(List.of()));
    }
}
