package ex87;

import common.Concert;
import common.Day;
import common.Movie;

/**
 * Client demonstration for Exercise 8.7 (Pull + ISP + Split Observer Interfaces).
 */
public final class Exercise87Demo {

    private Exercise87Demo() {
    }

    public static void main(String[] args) {
        System.out.println("=== Exercise 8.7: Pull + ISP + Two Observer Interfaces ===");
        Program program = new Program();

        ConcreteAdditionObserver addObserver = new ConcreteAdditionObserver();
        ConcreteRemovalObserver removalObserver = new ConcreteRemovalObserver();
        ConcreteFullProgramObserver fullObserver = new ConcreteFullProgramObserver();

        program.addObserver(addObserver);
        program.addObserver(removalObserver);
        program.addObserver((ProgramAdditionObserver) fullObserver);
        program.addObserver((ProgramRemovalObserver) fullObserver);

        program.add(new Movie("Arrival", 2016, 116), Day.MONDAY);
        program.add(new Concert("Autumn Symphony", "Montreal Orchestra", 90), Day.FRIDAY);
        program.remove(Day.MONDAY);
        program.clear();
    }
}
