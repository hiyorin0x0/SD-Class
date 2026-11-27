package common;

import java.util.Objects;

/**
 * Represents a live musical concert.
 */
public final class Concert implements Show {

    private final String aTitle;
    private final String aPerformer;
    private final int aRunningTime;

    public Concert(String pTitle, String pPerformer, int pRunningTime) {
        aTitle = Objects.requireNonNull(pTitle, "Title must not be null");
        aPerformer = Objects.requireNonNull(pPerformer, "Performer must not be null");
        aRunningTime = pRunningTime;
    }

    @Override
    public String description() {
        return String.format("%s by %s", aTitle, aPerformer);
    }

    @Override
    public int runningTime() {
        return aRunningTime;
    }

    @Override
    public Show copy() {
        return new Concert(aTitle, aPerformer, aRunningTime);
    }

    @Override
    public boolean equals(Object pOther) {
        if (this == pOther) {
            return true;
        }
        if (!(pOther instanceof Concert other)) {
            return false;
        }
        return aRunningTime == other.aRunningTime
                && aTitle.equals(other.aTitle)
                && aPerformer.equals(other.aPerformer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(aTitle, aPerformer, aRunningTime);
    }

    @Override
    public String toString() {
        return description();
    }
}
