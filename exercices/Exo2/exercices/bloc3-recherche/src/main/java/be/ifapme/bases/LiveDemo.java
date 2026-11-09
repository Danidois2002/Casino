package be.ifapme.bases;

import java.util.List;

// LIVE DEMO: the trainer writes this method in front of the class.
public class LiveDemo {

    // Is there an ace ("As") in the hand?
    //     ["Roi", "As", "Dame"] -> true
    public static boolean containsAce(List<String> cards) {
        return false;
    }

    public static void main(String[] args) {
        System.out.println("Attendu true  : " + containsAce(List.of("Roi", "As", "Dame")));
        System.out.println("Attendu true  : " + containsAce(List.of("As", "Roi")));
        System.out.println("Attendu false : " + containsAce(List.of("Roi", "Dame")));
    }
}
