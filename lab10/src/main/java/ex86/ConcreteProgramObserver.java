package ex86;

import common.Day;
import common.Show;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Dummy concrete observer class used to test and demonstrate Push notifications
 * from {@link Program} (Exercise 8.6).
 */
public class ConcreteProgramObserver implements ProgramObserver {

    private final Consumer<String> aOutput;
    private final List<String> aEvents = new ArrayList<>();

    public ConcreteProgramObserver() {
        this(System.out::println);
    }

    public ConcreteProgramObserver(Consumer<String> pOutput) {
        aOutput = Objects.requireNonNull(pOutput, "Output consumer must not be null");
    }

    private void record(String pMessage) {
        aEvents.add(pMessage);
        aOutput.accept(pMessage);
    }

    public List<String> getEvents() {
        return Collections.unmodifiableList(aEvents);
    }

    @Override
    public void showAdded(Show pShow, Day pDay) {
        record(String.format("[ADDED] %s on %s", pShow.description(), pDay));
    }

    @Override
    public void showRemoved(Show pShow, Day pDay) {
        String label = pShow.isNull() ? "<empty>" : pShow.description();
        record(String.format("[REMOVED] %s from %s", label, pDay));
    }

    @Override
    public void programCleared() {
        record("[CLEARED] All shows removed from program");
    }
}
