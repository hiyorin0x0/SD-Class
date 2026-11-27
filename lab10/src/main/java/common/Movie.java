package common;

import java.util.Objects;

/**
 * Represents a movie screening.
 */
public final class Movie implements Show {

    private final String aTitle;
    private final int aYear;
    private final int aRunningTime;

    public Movie(String pTitle, int pYear, int pRunningTime) {
        aTitle = Objects.requireNonNull(pTitle, "Title must not be null");
        aYear = pYear;
        aRunningTime = pRunningTime;
    }

    @Override
    public String description() {
        return String.format("%s (%d)", aTitle, aYear);
    }

    @Override
    public int runningTime() {
        return aRunningTime;
    }

    @Override
    public Show copy() {
        return new Movie(aTitle, aYear, aRunningTime);
    }

    @Override
    public boolean equals(Object pOther) {
        if (this == pOther) {
            return true;
        }
        if (!(pOther instanceof Movie other)) {
            return false;
        }
        return aYear == other.aYear
                && aRunningTime == other.aRunningTime
                && aTitle.equals(other.aTitle);
    }

    @Override
    public int hashCode() {
        return Objects.hash(aTitle, aYear, aRunningTime);
    }

    @Override
    public String toString() {
        return description();
    }
}
