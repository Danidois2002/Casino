package be.ifapme.bases;

import java.util.List;

// LIVE DEMO: the trainer writes this method in front of the class.
public class LiveDemo {

    // How many bets are strictly greater than 10?
    //     [10, 5, 20, 50] -> 2
    public static int countBigBets(List<Integer> bets) {
        return 0;
    }

    public static void main(String[] args) {
        System.out.println("Attendu 2 : " + countBigBets(List.of(10, 5, 20, 50)));
        System.out.println("Attendu 0 : " + countBigBets(List.of(1, 2)));
    }
}
