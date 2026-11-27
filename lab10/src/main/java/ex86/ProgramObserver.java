package ex86;

import common.Day;
import common.Show;

/**
 * Single abstract observer interface for {@link Program} using the Push data-flow
 * strategy (Exercise 8.6).
 */
public interface ProgramObserver {

    /**
     * Called when a show is added to a specific day in the program.
     *
     * @param pShow The show that was added.
     * @param pDay  The day the show was scheduled on.
     */
    void showAdded(Show pShow, Day pDay);

    /**
     * Called when a show is removed from a specific day in the program.
     *
     * @param pShow The show that was removed (may be the null show if none was scheduled).
     * @param pDay  The day from which the show was removed.
     */
    void showRemoved(Show pShow, Day pDay);

    /**
     * Called when the entire weekly program is cleared.
     */
    void programCleared();
}
