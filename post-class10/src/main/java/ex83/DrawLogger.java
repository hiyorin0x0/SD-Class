package ex83;

import java.util.Objects;
import java.util.Observable;
import java.util.Observer;
import java.util.function.Consumer;

/**
 * Concrete {@link Observer} that downcasts the untyped event argument to
 * {@link DeckChangeEvent} and prints drawn cards.
 */
@SuppressWarnings("deprecation")
public class DrawLogger implements Observer {

    private final Consumer<String> aOutput;

    public DrawLogger() {
        this(System.out::println);
    }

    public DrawLogger(Consumer<String> pOutput) {
        aOutput = Objects.requireNonNull(pOutput, "Output consumer must not be null");
    }

    @Override
    public void update(Observable pDeck, Object pEvent) {
        DeckChangeEvent event = (DeckChangeEvent) pEvent;
        if (event.getChangeType() == DeckChangeType.CARD_DRAWN) {
            event.getCard().ifPresent(card -> aOutput.accept(card + " drawn"));
        }
    }
}
