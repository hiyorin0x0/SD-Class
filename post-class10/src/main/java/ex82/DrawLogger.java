package ex82;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * Concrete observer that pulls {@link DeckView#getLastDrawn()} when a card is drawn.
 */
public class DrawLogger implements DeckObserver {

    private final Consumer<String> aOutput;

    public DrawLogger() {
        this(System.out::println);
    }

    public DrawLogger(Consumer<String> pOutput) {
        aOutput = Objects.requireNonNull(pOutput, "Output consumer must not be null");
    }

    @Override
    public void shuffled(DeckView pDeckView) {
        // No output required when shuffled
    }

    @Override
    public void cardDrawn(DeckView pDeckView) {
        aOutput.accept(pDeckView.getLastDrawn() + " drawn");
    }

    @Override
    public void cardPushed(DeckView pDeckView) {
        // No output required when pushed
    }
}
