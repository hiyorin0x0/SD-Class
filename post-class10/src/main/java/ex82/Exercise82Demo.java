package ex82;

import common.Card;

/**
 * Client demonstration for Exercise 8.2 (Pull data-flow + ISP via {@link DeckView}).
 */
public final class Exercise82Demo {

    private Exercise82Demo() {
    }

    public static void main(String[] args) {
        System.out.println("=== Exercise 8.2: Pull Data-Flow + ISP Observer ===");
        ObservableDeck deck = new ObservableDeck();
        deck.addObserver(new DrawLogger());
        deck.addObserver(new SizeStatus());

        deck.shuffle();
        Card first = deck.draw();
        deck.draw();
        deck.push(first);
    }
}
