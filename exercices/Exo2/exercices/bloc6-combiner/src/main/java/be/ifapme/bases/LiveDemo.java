package be.ifapme.bases;

import java.util.List;

// LIVE DEMO: the trainer writes this method in front of the class.
public class LiveDemo {

    // The average of the WINS only (strictly positive results), rounded down.
    // If there is no win: 0.
    //     [10, -5, 20, 0] -> 15      (10 + 20) / 2
    public static int averageWin(List<Integer> results) {
        return 0;
    }

    public static void main(String[] args) {
        System.out.println("Attendu 15 : " + averageWin(List.of(10, -5, 20, 0)));
        System.out.println("Attendu 0  : " + averageWin(List.of(-1, -2)));
    }
}
