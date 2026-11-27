package ex86;

import common.Concert;
import common.Day;
import common.Movie;

/**
 * Client demonstration for Exercise 8.6 (Push Observer on Program).
 */
public final class Exercise86Demo {

    private Exercise86Demo() {
    }

    public static void main(String[] args) {
        System.out.println("=== Exercise 8.6: Push Observer on Program ===");
        Program program = new Program();
        program.addObserver(new ConcreteProgramObserver());

        program.add(new Movie("Arrival", 2016, 116), Day.MONDAY);
        program.add(new Concert("Autumn Symphony", "Montreal Orchestra", 90), Day.FRIDAY);
        program.remove(Day.MONDAY);
        program.clear();
    }
}
