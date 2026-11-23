package ex83;

import common.Card;
import common.Rank;
import common.Suit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Observable;
import java.util.Objects;

/**
 * Observable playing-card deck inheriting observer infrastructure from the
 * superclass {@link java.util.Observable} (Exercise 8.3).
 *
 * <p>Demonstrates the pedagogical tradeoff behind why {@link Observable} and
 * {@link java.util.Observer} were deprecated in Java 9: single-inheritance lock-in,
 * untyped {@code Object} payloads, and downcast-prone observers.
 */
@SuppressWarnings("deprecation")
public class ObservableDeck extends Observable {

    private final List<Card> aCards = new ArrayList<>();

    public ObservableDeck() {
        shuffle();
    }

    public void shuffle() {
        aCards.clear();
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                aCards.add(Card.get(rank, suit));
            }
        }
        Collections.shuffle(aCards);
        setChanged();
        notifyObservers(new DeckChangeEvent(DeckChangeType.SHUFFLED));
    }

    public void push(Card pCard) {
        Objects.requireNonNull(pCard, "Card must not be null");
        aCards.add(pCard);
        setChanged();
        notifyObservers(new DeckChangeEvent(DeckChangeType.CARD_PUSHED, pCard));
    }

    public Card draw() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot draw from an empty deck");
        }
        Card card = aCards.remove(aCards.size() - 1);
        setChanged();
        notifyObservers(new DeckChangeEvent(DeckChangeType.CARD_DRAWN, card));
        return card;
    }

    public boolean isEmpty() {
        return aCards.isEmpty();
    }

    public List<Card> getCards() {
        return Collections.unmodifiableList(aCards);
    }
}
