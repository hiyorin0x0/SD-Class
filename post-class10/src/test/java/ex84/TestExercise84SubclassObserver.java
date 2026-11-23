package ex84;

import static org.junit.jupiter.api.Assertions.*;

import common.Card;
import ex81.DrawLogger;
import ex81.SizeStatus;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class TestExercise84SubclassObserver {

    @Test
    void testBaseDeckContainsZeroObserverCode() {
        assertEquals(Deck.class, ObservableDeck.class.getSuperclass());

        List<String> fieldNames = Arrays.stream(Deck.class.getDeclaredFields())
                .map(Field::getName)
                .toList();
        assertEquals(List.of("aCards"), fieldNames);

        List<String> methodNames = Arrays.stream(Deck.class.getDeclaredMethods())
                .map(Method::getName)
                .toList();
        assertFalse(methodNames.contains("addObserver"));
        assertFalse(methodNames.contains("removeObserver"));
    }

    @Test
    void testSubclassObservableDeckReusesExercise81Observers() {
        // Verifies constructor super() -> shuffle() does not throw NullPointerException
        ObservableDeck deck = new ObservableDeck();
        List<String> drawLogs = new ArrayList<>();
        List<String> sizeLogs = new ArrayList<>();

        deck.addObserver(new DrawLogger(drawLogs::add));
        deck.addObserver(new SizeStatus(sizeLogs::add));

        deck.shuffle();
        Card c1 = deck.draw();
        Card c2 = deck.draw();
        deck.push(c1);

        assertEquals(List.of(c1 + " drawn", c2 + " drawn"), drawLogs);
        assertEquals(List.of("52", "51", "50", "51"), sizeLogs);
    }
}
