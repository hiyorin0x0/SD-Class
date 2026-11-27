package ex87;

import common.Day;
import common.Show;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.function.Consumer;

/**
 * Concrete observer subscribing to both {@link ProgramAdditionObserver} and
 * {@link ProgramRemovalObserver} (corresponds to ConcreteObserver3).
 */
public class ConcreteFullProgramObserver
        implements ProgramAdditionObserver, ProgramRemovalObserver {

    private final Consumer<String> aOutput;
    private final List<String> aEvents = new ArrayList<>();

    public ConcreteFullProgramObserver() {
        this(System.out::println);
    }

    public ConcreteFullProgramObserver(Consumer<String> pOutput) {
        aOutput = Objects.requireNonNull(pOutput, "Output consumer must not be null");
    }

    public List<String> getEvents() {
        return Collections.unmodifiableList(aEvents);
    }

    private String summarizeSchedule(Iterable<Show> pProgram) {
        Day[] days = Day.values();
        StringJoiner joiner = new StringJoiner(", ", "[", "]");
        int idx = 0;
        for (Show show : pProgram) {
            if (!show.isNull() && idx < days.length) {
                joiner.add(days[idx].name() + "=" + show.description());
            }
            idx++;
        }
        return joiner.toString();
    }

    @Override
    public void showAdded(Iterable<Show> pProgram) {
        String message = "[FULL-OBSERVER] Added -> " + summarizeSchedule(pProgram);
        aEvents.add(message);
        aOutput.accept(message);
    }

    @Override
    public void showRemoved(Iterable<Show> pProgram) {
        String message = "[FULL-OBSERVER] Removed -> " + summarizeSchedule(pProgram);
        aEvents.add(message);
        aOutput.accept(message);
    }

    @Override
    public void programCleared() {
        String message = "[FULL-OBSERVER] Cleared -> []";
        aEvents.add(message);
        aOutput.accept(message);
    }
}
