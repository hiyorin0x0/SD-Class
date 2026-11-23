package ex81;

import common.Card;

/**
 * Client demonstration for Exercise 8.1 (Push data-flow Observer pattern).
 */
public final class Exercise81Demo {

    private Exercise81Demo() {
    }

    public static void main(String[] args) {
        System.out.println("=== Exercise 8.1: Push Data-Flow Observer ===");
        ObservableDeck deck = new ObservableDeck();
        deck.addObserver(new DrawLogger());
        deck.addObserver(new SizeStatus());

        deck.shuffle();
        Card first = deck.draw();
        deck.draw();
        deck.push(first);
    }
}
