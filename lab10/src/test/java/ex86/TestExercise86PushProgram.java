package ex86;

import static org.junit.jupiter.api.Assertions.*;

import common.Concert;
import common.Day;
import common.Movie;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class TestExercise86PushProgram {

    @Test
    void testPushNotificationsForAddRemoveAndClear() {
        Program program = new Program();
        List<String> logs = new ArrayList<>();
        ConcreteProgramObserver observer = new ConcreteProgramObserver(logs::add);
        program.addObserver(observer);

        Movie arrival = new Movie("Arrival", 2016, 116);
        Concert symphony = new Concert("Autumn Symphony", "Montreal Orchestra", 90);

        program.add(arrival, Day.MONDAY);
        program.add(symphony, Day.FRIDAY);
        program.remove(Day.MONDAY);
        program.clear();

        assertEquals(
                List.of(
                        "[ADDED] Arrival (2016) on MONDAY",
                        "[ADDED] Autumn Symphony by Montreal Orchestra on FRIDAY",
                        "[REMOVED] Arrival (2016) from MONDAY",
                        "[CLEARED] All shows removed from program"),
                logs);
        assertTrue(program.get(Day.MONDAY).isNull());
        assertTrue(program.get(Day.FRIDAY).isNull());
    }

    @Test
    void testRemoveObserverStopsFurtherNotifications() {
        Program program = new Program();
        List<String> logs = new ArrayList<>();
        ConcreteProgramObserver observer = new ConcreteProgramObserver(logs::add);
        program.addObserver(observer);

        program.add(new Movie("Inception", 2010, 148), Day.TUESDAY);
        program.removeObserver(observer);
        program.remove(Day.TUESDAY);
        program.clear();

        assertEquals(List.of("[ADDED] Inception (2010) on TUESDAY"), logs);
    }

    @Test
    void testRemovingEmptyDayPushesNullShow() {
        Program program = new Program();
        List<String> logs = new ArrayList<>();
        program.addObserver(new ConcreteProgramObserver(logs::add));

        program.remove(Day.SUNDAY);
        assertEquals(List.of("[REMOVED] <empty> from SUNDAY"), logs);
    }
}
