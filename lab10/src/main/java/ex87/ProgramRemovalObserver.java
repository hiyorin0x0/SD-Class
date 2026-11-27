package ex87;

import common.Show;

/**
 * Observer interface dedicated solely to removal and clearing events in {@link Program}
 * using the Pull data-flow strategy and Interface Segregation Principle (Exercise 8.7).
 */
public interface ProgramRemovalObserver {

    /**
     * Called when a show is removed from a day in the program.
     *
     * @param pProgram Read-only {@link Iterable} view over all seven days (Monday to Sunday).
     */
    void showRemoved(Iterable<Show> pProgram);

    /**
     * Called when the entire weekly program is cleared.
     */
    void programCleared();
}
