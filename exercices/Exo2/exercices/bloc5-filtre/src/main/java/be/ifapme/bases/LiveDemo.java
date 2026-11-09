package be.ifapme.bases;

import java.util.ArrayList;
import java.util.List;

// LIVE DEMO: the trainer writes this method in front of the class.
public class LiveDemo {

    // Keep only the winning results (strictly positive), in the same order.
    //     [5, -10, 20, 0] -> [5, 20]
    public static List<Integer> wins(List<Integer> results) {
        return null;
    }

    public static void main(String[] args) {
        System.out.println("Attendu [5, 20] : " + wins(List.of(5, -10, 20, 0)));
        System.out.println("Attendu []      : " + wins(List.of(-1, -2)));
    }
}
