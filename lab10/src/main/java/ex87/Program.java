package ex87;

import common.Day;
import common.Show;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/**
 * Observable weekly theater {@code Program} using the Pull data-flow strategy,
 * Interface Segregation Principle via {@link Iterable}{@code <Show>}, and two
 * distinct observer interfaces ({@link ProgramAdditionObserver} and
 * {@link ProgramRemovalObserver}) (Exercise 8.7).
 */
public class Program implements Iterable<Show> {

    private static final Show NULL_SHOW = createNullShow();

    private final EnumMap<Day, Show> aShows = new EnumMap<>(Day.class);
    private final List<ProgramAdditionObserver> aAdditionObservers = new ArrayList<>();
    private final List<ProgramRemovalObserver> aRemovalObservers = new ArrayList<>();

    public Program() {
        for (Day day : Day.values()) {
            aShows.put(day, NULL_SHOW);
        }
    }

    private static Show createNullShow() {
        return new Show() {
            @Override
            public String description() {
                return "";
            }

            @Override
            public int runningTime() {
                return 0;
            }

            @Override
            public Show copy() {
                return createNullShow();
            }

            @Override
            public boolean isNull() {
                return true;
            }

            @Override
            public boolean equals(Object pOther) {
                return pOther instanceof Show other && other.isNull();
            }

            @Override
            public int hashCode() {
                return 0;
            }
        };
    }

    public void addObserver(ProgramAdditionObserver pObserver) {
        Objects.requireNonNull(pObserver, "Addition observer must not be null");
        aAdditionObservers.add(pObserver);
    }

    public void addObserver(ProgramRemovalObserver pObserver) {
        Objects.requireNonNull(pObserver, "Removal observer must not be null");
        aRemovalObservers.add(pObserver);
    }

    public void removeObserver(ProgramAdditionObserver pObserver) {
        aAdditionObservers.remove(pObserver);
    }

    public void removeObserver(ProgramRemovalObserver pObserver) {
        aRemovalObservers.remove(pObserver);
    }

    public void add(Show pShow, Day pDay) {
        Objects.requireNonNull(pShow, "Show must not be null");
        Objects.requireNonNull(pDay, "Day must not be null");
        aShows.put(pDay, pShow);
        for (ProgramAdditionObserver observer : aAdditionObservers) {
            observer.showAdded(this);
        }
    }

    public void remove(Day pDay) {
        Objects.requireNonNull(pDay, "Day must not be null");
        aShows.put(pDay, NULL_SHOW);
        for (ProgramRemovalObserver observer : aRemovalObservers) {
            observer.showRemoved(this);
        }
    }

    public void clear() {
        for (Day day : Day.values()) {
            aShows.put(day, NULL_SHOW);
        }
        for (ProgramRemovalObserver observer : aRemovalObservers) {
            observer.programCleared();
        }
    }

    public Show get(Day pDay) {
        Objects.requireNonNull(pDay, "Day must not be null");
        return aShows.get(pDay);
    }

    /**
     * Iterates over all seven days of the week in predictable order (MONDAY to SUNDAY)
     * through an unmodifiable view so observers cannot mutate the program via
     * {@link Iterator#remove()}.
     */
    @Override
    public Iterator<Show> iterator() {
        return Collections.unmodifiableCollection(aShows.values()).iterator();
    }
}
