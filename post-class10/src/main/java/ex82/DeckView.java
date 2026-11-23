package ex82;

import common.Card;
import java.util.List;

/**
 * Segregated read-only view of an observable deck (Interface Segregation Principle).
 * Exposes only query operations so observers using the Pull data-flow strategy
 * cannot directly invoke mutators such as {@code shuffle}, {@code draw}, or {@code push}.
 */
public interface DeckView {

    /**
     * @return An unmodifiable view of all cards currently in the deck.
     */
    List<Card> getCards();

    /**
     * @return True if and only if the deck contains no cards.
     */
    boolean isEmpty();

    /**
     * @return The most recently drawn card.
     * @throws IllegalStateException if no card has been drawn since initialization or last shuffle.
     */
    Card getLastDrawn();

    /**
     * Convenience default query implemented purely through {@link #getCards()}.
     *
     * @return Current number of cards in the deck.
     */
    default int size() {
        return getCards().size();
    }
}
