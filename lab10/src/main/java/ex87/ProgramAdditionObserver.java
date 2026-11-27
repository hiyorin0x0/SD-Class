package ex87;

import common.Show;

/**
 * Observer interface dedicated solely to addition events in {@link Program}
 * using the Pull data-flow strategy and Interface Segregation Principle (Exercise 8.7).
 */
public interface ProgramAdditionObserver {

    /**
     * Called when a show is added to the program.
     *
     * @param pProgram Read-only {@link Iterable} view over all seven days (Monday to Sunday).
     */
    void showAdded(Iterable<Show> pProgram);
}
