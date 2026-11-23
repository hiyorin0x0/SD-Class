package ex82;

/**
 * Abstract Observer interface using the Pull data-flow strategy.
 * Observers receive a read-only {@link DeckView} rather than mutated event payloads.
 */
public interface DeckObserver {

    void shuffled(DeckView pDeckView);

    void cardDrawn(DeckView pDeckView);

    void cardPushed(DeckView pDeckView);
}
