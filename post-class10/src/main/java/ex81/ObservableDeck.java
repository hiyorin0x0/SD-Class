package ex81;

import common.Card;
import common.Rank;
import common.Suit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Observable playing-card deck applying the Observer pattern with Push data-flow
 * (DesignBook Chapter 8, Exercise 1).
 */
public class ObservableDeck {

    private final List<Card> aCards = new ArrayList<>();
    private final List<DeckObserver> aObservers = new ArrayList<>();

    /**
     * Creates a new deck of 52 cards, shuffled.
     */
    public ObservableDeck() {
        shuffle();
    }

    /**
     * Registers an observer to be notified of deck state changes.
     *
     * @param pObserver Non-null observer to add.
     */
    public void addObserver(DeckObserver pObserver) {
        Objects.requireNonNull(pObserver, "Observer must not be null");
        aObservers.add(pObserver);
    }

    /**
     * Unregisters an observer from notifications.
     *
     * @param pObserver Observer to remove.
     */
    public void removeObserver(DeckObserver pObserver) {
        aObservers.remove(pObserver);
    }

    /**
     * Reinitializes the deck with all 52 cards and shuffles them.
     */
    public void shuffle() {
        aCards.clear();
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                aCards.add(Card.get(rank, suit));
            }
        }
        Collections.shuffle(aCards);
        for (DeckObserver observer : aObservers) {
            observer.shuffled();
        }
    }

    /**
     * Places {@code pCard} on top of the deck.
     *
     * @param pCard Non-null card to push.
     */
    public void push(Card pCard) {
        Objects.requireNonNull(pCard, "Card must not be null");
        aCards.add(pCard);
        for (DeckObserver observer : aObservers) {
            observer.cardPushed(pCard);
        }
    }

    /**
     * Draws and removes the card from the top of the deck.
     *
     * @return The drawn card.
     * @throws IllegalStateException if the deck is empty.
     */
    public Card draw() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot draw from an empty deck");
        }
        Card card = aCards.remove(aCards.size() - 1);
        for (DeckObserver observer : aObservers) {
            observer.cardDrawn(card);
        }
        return card;
    }

    /**
     * @return True if and only if there are no cards in the deck.
     */
    public boolean isEmpty() {
        return aCards.isEmpty();
    }

    /**
     * @return An unmodifiable view of the cards currently in the deck.
     */
    public List<Card> getCards() {
        return Collections.unmodifiableList(aCards);
    }
}
