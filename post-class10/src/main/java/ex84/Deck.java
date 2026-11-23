package ex84;

import common.Card;
import common.Rank;
import common.Suit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Clean, non-observable playing-card deck (Chapter 2 baseline).
 * Contains zero observer-related code; observation is added solely in
 * the subclass {@link ObservableDeck} (Exercise 8.4).
 */
public class Deck {

    private final List<Card> aCards = new ArrayList<>();

    public Deck() {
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
    }

    public void push(Card pCard) {
        Objects.requireNonNull(pCard, "Card must not be null");
        aCards.add(pCard);
    }

    public Card draw() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot draw from an empty deck");
        }
        return aCards.remove(aCards.size() - 1);
    }

    public boolean isEmpty() {
        return aCards.isEmpty();
    }

    public List<Card> getCards() {
        return Collections.unmodifiableList(aCards);
    }
}
