package ex84;

import common.Card;
import ex81.DeckObserver;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Subclass adding Observer support on top of {@link Deck} (Exercise 8.4),
 * reusing {@link ex81.DeckObserver}, {@link ex81.DrawLogger}, and {@link ex81.SizeStatus}
 * from Exercise 8.1 unchanged.
 *
 * <p>Note: Because {@link Deck#Deck()} invokes {@link #shuffle()} during super-constructor
 * execution before subclass fields are initialized, {@code aObservers} may still be
 * {@code null} on that initial call and must be guarded accordingly.
 */
public class ObservableDeck extends Deck {

    private final List<DeckObserver> aObservers = new ArrayList<>();

    public void addObserver(DeckObserver pObserver) {
        Objects.requireNonNull(pObserver, "Observer must not be null");
        aObservers.add(pObserver);
    }

    public void removeObserver(DeckObserver pObserver) {
        aObservers.remove(pObserver);
    }

    @Override
    public void shuffle() {
        super.shuffle();
        if (aObservers == null) {
            return; // Guard against super-constructor calling overridable shuffle()
        }
        for (DeckObserver observer : aObservers) {
            observer.shuffled();
        }
    }

    @Override
    public void push(Card pCard) {
        super.push(pCard);
        for (DeckObserver observer : aObservers) {
            observer.cardPushed(pCard);
        }
    }

    @Override
    public Card draw() {
        Card card = super.draw();
        for (DeckObserver observer : aObservers) {
            observer.cardDrawn(card);
        }
        return card;
    }
}
