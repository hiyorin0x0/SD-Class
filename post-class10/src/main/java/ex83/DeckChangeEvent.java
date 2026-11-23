package ex83;

import common.Card;
import java.util.Objects;
import java.util.Optional;

/**
 * Event payload passed via {@link java.util.Observable#notifyObservers(Object)}.
 */
public final class DeckChangeEvent {

    private final DeckChangeType aChangeType;
    private final Optional<Card> aCard;

    public DeckChangeEvent(DeckChangeType pType) {
        aChangeType = Objects.requireNonNull(pType, "Change type must not be null");
        aCard = Optional.empty();
    }

    public DeckChangeEvent(DeckChangeType pType, Card pCard) {
        aChangeType = Objects.requireNonNull(pType, "Change type must not be null");
        aCard = Optional.of(Objects.requireNonNull(pCard, "Card must not be null"));
    }

    public DeckChangeType getChangeType() {
        return aChangeType;
    }

    public Optional<Card> getCard() {
        return aCard;
    }
}
