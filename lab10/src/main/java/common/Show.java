package common;

/**
 * Represents a theater performance (Exercise 6.13 baseline with Null Object & copy support).
 */
public interface Show {

    String description();

    int runningTime();

    Show copy();

    default boolean isNull() {
        return false;
    }
}
