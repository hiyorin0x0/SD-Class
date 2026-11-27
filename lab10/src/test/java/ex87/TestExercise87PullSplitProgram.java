package ex87;

import static org.junit.jupiter.api.Assertions.*;

import common.Concert;
import common.Day;
import common.Movie;
import common.Show;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.junit.jupiter.api.Test;

class TestExercise87PullSplitProgram {

    @Test
    void testSplitObserverInterfacesReceiveOnlySubscribedEvents() {
        Program program = new Program();
        List<String> addLogs = new ArrayList<>();
        List<String> removeLogs = new ArrayList<>();
        List<String> fullLogs = new ArrayList<>();

        ConcreteAdditionObserver addObs = new ConcreteAdditionObserver(addLogs::add);
        ConcreteRemovalObserver remObs = new ConcreteRemovalObserver(removeLogs::add);
        ConcreteFullProgramObserver fullObs = new ConcreteFullProgramObserver(fullLogs::add);

        program.addObserver(addObs);
        program.addObserver(remObs);
        program.addObserver((ProgramAdditionObserver) fullObs);
        program.addObserver((ProgramRemovalObserver) fullObs);

        program.add(new Movie("Arrival", 2016, 116), Day.MONDAY);
        program.add(new Concert("Autumn Symphony", "Montreal Orchestra", 90), Day.FRIDAY);
        program.remove(Day.MONDAY);
        program.clear();

        // Addition observer only receives the 2 add events
        assertEquals(
                List.of(
                        "[ADD-OBSERVER] Show added; active shows count = 1",
                        "[ADD-OBSERVER] Show added; active shows count = 2"),
                addLogs);

        // Removal observer only receives remove and clear events
        assertEquals(
                List.of(
                        "[REMOVE-OBSERVER] Show removed; remaining active shows = 1",
                        "[REMOVE-OBSERVER] Program cleared"),
                removeLogs);

        // Full observer receives all 4 events in chronological order
        assertEquals(
                List.of(
                        "[FULL-OBSERVER] Added -> [MONDAY=Arrival (2016)]",
                        "[FULL-OBSERVER] Added -> [MONDAY=Arrival (2016), FRIDAY=Autumn Symphony by Montreal Orchestra]",
                        "[FULL-OBSERVER] Removed -> [FRIDAY=Autumn Symphony by Montreal Orchestra]",
                        "[FULL-OBSERVER] Cleared -> []"),
                fullLogs);
    }

    @Test
    void testInterfaceSegregationReadOnlyIterableAndPredictableOrder() throws Exception {
        // Verify observer callbacks accept Iterable<Show> rather than Program
        Method showAdded = ProgramAdditionObserver.class.getMethod("showAdded", Iterable.class);
        Method showRemoved = ProgramRemovalObserver.class.getMethod("showRemoved", Iterable.class);
        assertEquals(Iterable.class, showAdded.getParameterTypes()[0]);
        assertEquals(Iterable.class, showRemoved.getParameterTypes()[0]);

        Program program = new Program();
        Movie m1 = new Movie("Arrival", 2016, 116);
        Concert c1 = new Concert("Jazz Night", "Quartet", 80);
        program.add(m1, Day.MONDAY);
        program.add(c1, Day.SUNDAY);

        // Predictable order: 7 slots from MONDAY (index 0) to SUNDAY (index 6)
        List<Show> iterated = new ArrayList<>();
        for (Show show : program) {
            iterated.add(show);
        }
        assertEquals(7, iterated.size());
        assertEquals(m1, iterated.get(0));
        assertTrue(iterated.get(1).isNull());
        assertEquals(c1, iterated.get(6));

        // Iterator must not allow mutation via remove()
        Iterator<Show> it = program.iterator();
        it.next();
        assertThrows(UnsupportedOperationException.class, it::remove);
    }
}
