package ex81;

import static org.junit.jupiter.api.Assertions.*;

import common.Card;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class TestExercise81PushObserver {

    @Test
    void testDrawLoggerAndSizeStatusAfterShuffle() {
        ObservableDeck deck = new ObservableDeck();
        List<String> drawLogs = new ArrayList<>();
        List<String> sizeLogs = new ArrayList<>();

        DrawLogger drawLogger = new DrawLogger(drawLogs::add);
        SizeStatus sizeStatus = new SizeStatus(sizeLogs::add);
        deck.addObserver(drawLogger);
        deck.addObserver(sizeStatus);

        deck.shuffle();
        Card c1 = deck.draw();
        Card c2 = deck.draw();
        deck.push(c1);

        assertEquals(List.of(c1 + " drawn", c2 + " drawn"), drawLogs);
        assertEquals(List.of("52", "51", "50", "51"), sizeLogs);
        assertEquals(51, sizeStatus.currentSize());
    }

    @Test
    void testSizeStatusUnknownBeforeObservingShuffle() {
        ObservableDeck deck = new ObservableDeck();
        List<String> sizeLogs = new ArrayList<>();
        SizeStatus sizeStatus = new SizeStatus(sizeLogs::add);
        deck.addObserver(sizeStatus);

        Card drawn = deck.draw();
        deck.push(drawn);

        assertEquals(List.of("Size unknown", "Size unknown"), sizeLogs);
        assertEquals(-1, sizeStatus.currentSize());
    }

    @Test
    void testRemoveObserverStopsNotifications() {
        ObservableDeck deck = new ObservableDeck();
        List<String> drawLogs = new ArrayList<>();
        DrawLogger drawLogger = new DrawLogger(drawLogs::add);
        deck.addObserver(drawLogger);

        Card first = deck.draw();
        deck.removeObserver(drawLogger);
        deck.draw();

        assertEquals(List.of(first + " drawn"), drawLogs);
    }
}
