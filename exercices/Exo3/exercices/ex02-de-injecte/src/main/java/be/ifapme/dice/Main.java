package be.ifapme.dice;

/** Ten plays on "pair" (▶ Run). */
public class Main {

    public static void main(String[] args) {
        EvenOddGame game = new EvenOddGame(new RandomDie()); // the real die is chosen HERE
        for (int i = 0; i < 10; i++) {
            int gain = game.play(Parity.EVEN);
            System.out.println("Le dé fait " + game.getLastRoll() + " → gain : " + gain + " €");
        }
    }
}
