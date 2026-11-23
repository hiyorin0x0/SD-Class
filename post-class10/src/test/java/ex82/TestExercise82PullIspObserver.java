package ex82;

import static org.junit.jupiter.api.Assertions.*;

import common.Card;
import common.Rank;
import common.Suit;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;

class TestExercise82PullIspObserver {

    @Test
    void testDeckViewInterfaceSegregationReadOnlyContract() {
        assertTrue(DeckView.class.isInterface());
        assertTrue(DeckView.class.isAssignableFrom(ObservableDeck.class));

        Set<String> viewMethods = Arrays.stream(DeckView.class.getMethods())
                .map(Method::getName)
                .collect(Collectors.toSet());

        assertEquals(Set.of("getCards", "isEmpty", "getLastDrawn", "size"), viewMethods);
        assertFalse(viewMethods.contains("shuffle"));
        assertFalse(viewMethods.contains("draw"));
        assertFalse(viewMethods.contains("push"));
        assertFalse(viewMethods.contains("addObserver"));

        ObservableDeck deck = new ObservableDeck();
        DeckView view = deck;
        assertThrows(UnsupportedOperationException.class,
                () -> view.getCards().add(Card.get(Rank.ACE, Suit.SPADES)));
    }

    @Test
    void testPullObserversWorkImmediatelyWithoutInitialShuffle() {
        ObservableDeck deck = new ObservableDeck();
        List<String> drawLogs = new ArrayList<>();
        List<String> sizeLogs = new ArrayList<>();

        deck.addObserver(new DrawLogger(drawLogs::add));
        deck.addObserver(new SizeStatus(sizeLogs::add));

        // Even without calling shuffle() after registration, SizeStatus pulls exact size
        Card c1 = deck.draw();
        Card c2 = deck.draw();
        deck.push(c1);
        deck.shuffle();

        assertEquals(List.of(c1 + " drawn", c2 + " drawn"), drawLogs);
        assertEquals(List.of("51", "50", "51", "52"), sizeLogs);
    }

    @Test
    void testGetLastDrawnThrowsBeforeDrawAndAfterShuffle() {
        ObservableDeck deck = new ObservableDeck();
        assertThrows(IllegalStateException.class, deck::getLastDrawn);

        Card c1 = deck.draw();
        assertSame(c1, deck.getLastDrawn());

        deck.shuffle();
        assertThrows(IllegalStateException.class, deck::getLastDrawn);
    }
}
