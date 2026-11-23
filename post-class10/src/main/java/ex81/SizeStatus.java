package ex81;

import common.Card;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Concrete observer that tracks and prints the deck size whenever it changes,
 * computing the size solely from model-event callbacks without requiring size
 * in {@link DeckObserver}.
 */
public class SizeStatus implements DeckObserver {

    private static final int FULL_DECK_SIZE = 52;

    private final Consumer<String> aOutput;
    private int aSize = -1;

    public SizeStatus() {
        this(System.out::println);
    }

    public SizeStatus(Consumer<String> pOutput) {
        aOutput = Objects.requireNonNull(pOutput, "Output consumer must not be null");
    }

    public int currentSize() {
        return aSize;
    }

    @Override
    public void shuffled() {
        aSize = FULL_DECK_SIZE;
        aOutput.accept(Integer.toString(aSize));
    }

    @Override
    public void cardDrawn(Card pCard) {
        if (aSize >= 0) {
            aSize--;
            aOutput.accept(Integer.toString(aSize));
        } else {
            aOutput.accept("Size unknown");
        }
    }

    @Override
    public void cardPushed(Card pCard) {
        if (aSize >= 0) {
            aSize++;
            aOutput.accept(Integer.toString(aSize));
        } else {
            aOutput.accept("Size unknown");
        }
    }
}
