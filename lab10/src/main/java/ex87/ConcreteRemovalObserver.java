package ex87;

import common.Show;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Concrete observer interested only in show removals and clears
 * (corresponds to ConcreteObserver2).
 */
public class ConcreteRemovalObserver implements ProgramRemovalObserver {

    private final Consumer<String> aOutput;
    private final List<String> aEvents = new ArrayList<>();

    public ConcreteRemovalObserver() {
        this(System.out::println);
    }

    public ConcreteRemovalObserver(Consumer<String> pOutput) {
        aOutput = Objects.requireNonNull(pOutput, "Output consumer must not be null");
    }

    public List<String> getEvents() {
        return Collections.unmodifiableList(aEvents);
    }

    @Override
    public void showRemoved(Iterable<Show> pProgram) {
        int activeCount = 0;
        for (Show show : pProgram) {
            if (!show.isNull()) {
                activeCount++;
            }
        }
        String message = "[REMOVE-OBSERVER] Show removed; remaining active shows = " + activeCount;
        aEvents.add(message);
        aOutput.accept(message);
    }

    @Override
    public void programCleared() {
        String message = "[REMOVE-OBSERVER] Program cleared";
        aEvents.add(message);
        aOutput.accept(message);
    }
}
