package ex83;

import java.util.Objects;
import java.util.Observable;
import java.util.Observer;
import java.util.function.Consumer;

/**
 * Concrete {@link Observer} that downcasts {@link Observable} to {@link ObservableDeck}
 * to print the deck size on every change.
 */
@SuppressWarnings("deprecation")
public class SizeStatus implements Observer {

    private final Consumer<String> aOutput;

    public SizeStatus() {
        this(System.out::println);
    }

    public SizeStatus(Consumer<String> pOutput) {
        aOutput = Objects.requireNonNull(pOutput, "Output consumer must not be null");
    }

    @Override
    public void update(Observable pDeck, Object pEvent) {
        aOutput.accept(Integer.toString(((ObservableDeck) pDeck).getCards().size()));
    }
}
