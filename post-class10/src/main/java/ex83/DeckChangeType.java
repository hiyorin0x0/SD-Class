package ex83;

/**
 * Event types emitted by {@link ObservableDeck} through {@link java.util.Observable}.
 */
public enum DeckChangeType {
    SHUFFLED,
    CARD_DRAWN,
    CARD_PUSHED
}
