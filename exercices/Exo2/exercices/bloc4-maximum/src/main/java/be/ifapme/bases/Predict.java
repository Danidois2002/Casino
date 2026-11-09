package be.ifapme.bases;

import java.util.List;

// PART A: do NOT run this file before writing your predictions in REPONSES.txt.
public class Predict {

    public static void main(String[] args) {
        List<Integer> scores = List.of(3, 9, 4, 9, 1);

        // Snippet 1
        int best = scores.get(0);
        for (int score : scores) {
            if (score > best) {
                best = score;
            }
        }
        System.out.println("1) " + best);

        // Snippet 2
        int worst = scores.get(0);
        for (int score : scores) {
            if (score < worst) {
                worst = score;
            }
        }
        System.out.println("2) " + worst);

        // Snippet 3
        List<Integer> losses = List.of(-3, -1, -7);
        int biggest = 0;
        for (int loss : losses) {
            if (loss > biggest) {
                biggest = loss;
            }
        }
        System.out.println("3) " + biggest);

        // Snippet 4
        int bestIndex = 0;
        for (int i = 0; i < scores.size(); i++) {
            if (scores.get(i) > scores.get(bestIndex)) {
                bestIndex = i;
            }
        }
        System.out.println("4) " + bestIndex);
    }
}
