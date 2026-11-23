package ex82;

import common.Card;
import common.Rank;
import common.Suit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Observable playing-card deck using the Pull data-flow strategy and
 * implementing the read-only {@link DeckView} interface (Exercise 8.2).
 */
public class ObservableDeck implements DeckView {

    private final List<Card> aCards = new ArrayList<>();
    private final List<DeckObserver> aObservers = new ArrayList<>();
    private Optional<Card> aLastDrawn = Optional.empty();

    public ObservableDeck() {
        shuffle();
    }

    public void addObserver(DeckObserver pObserver) {
        Objects.requireNonNull(pObserver, "Observer must not be null");
        aObservers.add(pObserver);
    }

    public void removeObserver(DeckObserver pObserver) {
        aObservers.remove(pObserver);
    }

    public void shuffle() {
        aCards.clear();
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                aCards.add(Card.get(rank, suit));
            }
        }
        Collections.shuffle(aCards);
        aLastDrawn = Optional.empty();
        for (DeckObserver observer : aObservers) {
            observer.shuffled(this);
        }
    }

    public void push(Card pCard) {
        Objects.requireNonNull(pCard, "Card must not be null");
        aCards.add(pCard);
        for (DeckObserver observer : aObservers) {
            observer.cardPushed(this);
        }
    }

    public Card draw() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot draw from an empty deck");
        }
        Card card = aCards.remove(aCards.size() - 1);
        aLastDrawn = Optional.of(card);
        for (DeckObserver observer : aObservers) {
            observer.cardDrawn(this);
        }
        return card;
    }

    @Override
    public Card getLastDrawn() {
        return aLastDrawn.orElseThrow(
                () -> new IllegalStateException("No card has been drawn yet"));
    }

    @Override
    public boolean isEmpty() {
        return aCards.isEmpty();
    }

    @Override
    public List<Card> getCards() {
        return Collections.unmodifiableList(aCards);
    }
}
