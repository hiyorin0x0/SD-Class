package ex81;

import common.Card;

/**
 * Abstract Observer interface for {@link ObservableDeck} using the Push data-flow strategy.
 * Callbacks reflect state-changing operations on the deck without overfitting to specific
 * concrete observer requirements.
 */
public interface DeckObserver {

    /**
     * Called after the deck is reinitialized and shuffled (52 cards).
     */
    void shuffled();

    /**
     * Called after a card is drawn from the top of the deck.
     *
     * @param pCard The card that was drawn.
     */
    void cardDrawn(Card pCard);

    /**
     * Called after a card is pushed onto the top of the deck.
     *
     * @param pCard The card that was pushed.
     */
    void cardPushed(Card pCard);
}
