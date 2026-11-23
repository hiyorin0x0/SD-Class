package ex83;

import common.Card;

/**
 * Client demonstration for Exercise 8.3 (Observer support in superclass {@link java.util.Observable}).
 */
@SuppressWarnings("deprecation")
public final class Exercise83Demo {

    private Exercise83Demo() {
    }

    public static void main(String[] args) {
        System.out.println("=== Exercise 8.3: Superclass java.util.Observable ===");
        ObservableDeck deck = new ObservableDeck();
        deck.addObserver(new DrawLogger());
        deck.addObserver(new SizeStatus());

        deck.shuffle();
        Card first = deck.draw();
        deck.draw();
        deck.push(first);
    }
}
