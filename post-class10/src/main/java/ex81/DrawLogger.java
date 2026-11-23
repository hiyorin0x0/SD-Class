package ex81;

import common.Card;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Concrete observer that logs a description of any card drawn from the deck.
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
    public void shuffled() {
        // No output required when shuffled
    }

    @Override
    public void cardDrawn(Card pCard) {
        aOutput.accept(pCard + " drawn");
    }

    @Override
    public void cardPushed(Card pCard) {
        // No output required when pushed
    }
}
