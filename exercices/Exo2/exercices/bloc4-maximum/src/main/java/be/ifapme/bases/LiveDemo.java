package be.ifapme.bases;

import java.util.List;

// LIVE DEMO: the trainer writes this method in front of the class.
public class LiveDemo {

    // The best score of the evening. The list is never empty.
    //     [12, 40, 7] -> 40
    public static int bestScore(List<Integer> scores) {
        return 0;
    }

    public static void main(String[] args) {
        System.out.println("Attendu 40 : " + bestScore(List.of(12, 40, 7)));
        System.out.println("Attendu -2 : " + bestScore(List.of(-5, -2, -8)));
    }
}
