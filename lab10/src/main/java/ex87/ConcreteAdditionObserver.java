package ex87;

import common.Show;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Concrete observer interested only in show additions (corresponds to ConcreteObserver1).
 */
public class ConcreteAdditionObserver implements ProgramAdditionObserver {

    private final Consumer<String> aOutput;
    private final List<String> aEvents = new ArrayList<>();

    public ConcreteAdditionObserver() {
        this(System.out::println);
    }

    public ConcreteAdditionObserver(Consumer<String> pOutput) {
        aOutput = Objects.requireNonNull(pOutput, "Output consumer must not be null");
    }

    public List<String> getEvents() {
        return Collections.unmodifiableList(aEvents);
    }

    @Override
    public void showAdded(Iterable<Show> pProgram) {
        int activeCount = 0;
        for (Show show : pProgram) {
            if (!show.isNull()) {
                activeCount++;
            }
        }
        String message = "[ADD-OBSERVER] Show added; active shows count = " + activeCount;
        aEvents.add(message);
        aOutput.accept(message);
    }
}
