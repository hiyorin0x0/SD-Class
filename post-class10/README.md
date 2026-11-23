# Chapter 8, Exercises 8.1 – 8.4 — Observer Design Pattern Variants on `Deck`

Implements and verifies Exercises 8.1 through 8.4 from [DesignBook Chapter 8](https://github.com/prmr/DesignBook/blob/master/exercises/e-chapter8.md) (Martin P. Robillard) in Java 17 with JUnit 5.

## Packages

- **`common`**: Immutable Flyweight `Card`, `Rank`, and `Suit`.
- **`ex81` (Exercise 8.1 — Push Data-Flow)**:
  - `ObservableDeck`, `DeckObserver` (`shuffled()`, `cardDrawn(Card)`, `cardPushed(Card)`), `DrawLogger`, `SizeStatus`, `Exercise81Demo`.
  - Callbacks reflect model state changes directly; `SizeStatus` infers size internally from events (`52` on `shuffled()`, `+/- 1` thereafter, or `"Size unknown"` prior to observing `shuffle()`).
- **`ex82` (Exercise 8.2 — Pull Data-Flow + Interface Segregation Principle)**:
  - `DeckView` read-only interface (`getCards()`, `isEmpty()`, `getLastDrawn()`, `default size()`), `ObservableDeck implements DeckView`, `DeckObserver`, `DrawLogger`, `SizeStatus`, `Exercise82Demo`.
  - Observers receive `DeckView` rather than `ObservableDeck`, enforcing read-only access at compile time.
- **`ex83` (Exercise 8.3 — Observer Support in Superclass)**:
  - `ObservableDeck extends java.util.Observable`, `DeckChangeType`, `DeckChangeEvent`, `DrawLogger implements Observer`, `SizeStatus implements Observer`, `Exercise83Demo`.
  - Demonstrates advantages (no custom observer list/interface in `Deck`) and disadvantages (single-inheritance lock-in, no non-observable `Deck`, untyped `update(Observable, Object)` requiring downcasts).
- **`ex84` (Exercise 8.4 — Observer Support in Subclass)**:
  - Clean `Deck` with zero observer code; `ObservableDeck extends Deck` overriding `shuffle()`, `push(Card)`, `draw()` (guarding the `super()` constructor call to `shuffle()`) and reusing `ex81` observers unchanged.

## Run Tests & Demos

With JDK 17+ and Maven:

```shell
mvn test
```
