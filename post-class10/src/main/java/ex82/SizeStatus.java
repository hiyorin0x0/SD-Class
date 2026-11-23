package ex82;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * Concrete observer that pulls the exact current size via {@link DeckView#size()}.
 */
public class SizeStatus implements DeckObserver {

    private final Consumer<String> aOutput;

    public SizeStatus() {
        this(System.out::println);
    }

    public SizeStatus(Consumer<String> pOutput) {
        aOutput = Objects.requireNonNull(pOutput, "Output consumer must not be null");
    }

    @Override
    public void shuffled(DeckView pDeckView) {
        aOutput.accept(Integer.toString(pDeckView.size()));
    }

    @Override
    public void cardDrawn(DeckView pDeckView) {
        aOutput.accept(Integer.toString(pDeckView.size()));
    }

    @Override
    public void cardPushed(DeckView pDeckView) {
        aOutput.accept(Integer.toString(pDeckView.size()));
    }
}
