package ex84;

import common.Card;
import ex81.DrawLogger;
import ex81.SizeStatus;

/**
 * Client demonstration for Exercise 8.4 (Observer support isolated in subclass {@link ObservableDeck}).
 */
public final class Exercise84Demo {

    private Exercise84Demo() {
    }

    public static void main(String[] args) {
        System.out.println("=== Exercise 8.4: Subclass ObservableDeck extends Deck ===");
        ObservableDeck deck = new ObservableDeck();
        deck.addObserver(new DrawLogger());
        deck.addObserver(new SizeStatus());

        deck.shuffle();
        Card first = deck.draw();
        deck.draw();
        deck.push(first);
    }
}
