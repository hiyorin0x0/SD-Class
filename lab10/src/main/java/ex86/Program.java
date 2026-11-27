package ex86;

import common.Day;
import common.Show;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Objects;

/**
 * Observable weekly theater {@code Program} (based on Exercise 6.13 with Null Object
 * pattern) applying the Observer pattern with Push data-flow and a single
 * {@link ProgramObserver} interface (Exercise 8.6).
 */
public class Program {

    private static final Show NULL_SHOW = createNullShow();

    private final EnumMap<Day, Show> aShows = new EnumMap<>(Day.class);
    private final List<ProgramObserver> aObservers = new ArrayList<>();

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

    public void addObserver(ProgramObserver pObserver) {
        Objects.requireNonNull(pObserver, "Observer must not be null");
        aObservers.add(pObserver);
    }

    public void removeObserver(ProgramObserver pObserver) {
        aObservers.remove(pObserver);
    }

    public void add(Show pShow, Day pDay) {
        Objects.requireNonNull(pShow, "Show must not be null");
        Objects.requireNonNull(pDay, "Day must not be null");
        aShows.put(pDay, pShow);
        for (ProgramObserver observer : aObservers) {
            observer.showAdded(pShow, pDay);
        }
    }

    public void remove(Day pDay) {
        Objects.requireNonNull(pDay, "Day must not be null");
        Show removed = aShows.put(pDay, NULL_SHOW);
        for (ProgramObserver observer : aObservers) {
            observer.showRemoved(removed, pDay);
        }
    }

    public void clear() {
        for (Day day : Day.values()) {
            aShows.put(day, NULL_SHOW);
        }
        for (ProgramObserver observer : aObservers) {
            observer.programCleared();
        }
    }

    public Show get(Day pDay) {
        Objects.requireNonNull(pDay, "Day must not be null");
        return aShows.get(pDay);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Day day : Day.values()) {
            sb.append(String.format("%9s: %s%n", day.name(), aShows.get(day).description()));
        }
        return sb.toString();
    }
}
