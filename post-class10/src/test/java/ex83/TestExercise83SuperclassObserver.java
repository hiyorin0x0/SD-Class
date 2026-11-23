package ex83;

import static org.junit.jupiter.api.Assertions.*;

import common.Card;
import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
class TestExercise83SuperclassObserver {

    @Test
    void testHierarchyUsesJavaUtilObservableAndObserver() {
        assertEquals(Observable.class, ObservableDeck.class.getSuperclass());
        assertTrue(Observer.class.isAssignableFrom(DrawLogger.class));
        assertTrue(Observer.class.isAssignableFrom(SizeStatus.class));
    }

    @Test
    void testSuperclassObservableNotifications() {
        ObservableDeck deck = new ObservableDeck();
        List<String> drawLogs = new ArrayList<>();
        List<String> sizeLogs = new ArrayList<>();

        deck.addObserver(new DrawLogger(drawLogs::add));
        deck.addObserver(new SizeStatus(sizeLogs::add));

        deck.shuffle();
        Card c1 = deck.draw();
        deck.draw();
        deck.push(c1);

        assertEquals(2, drawLogs.size());
        assertTrue(drawLogs.get(0).equals(c1 + " drawn"));
        assertEquals(List.of("52", "51", "50", "51"), sizeLogs);
    }
}
