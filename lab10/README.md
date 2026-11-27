# Chapter 8, Exercises 8.6 & 8.7 — Observer Pattern on `Program` (Push vs. Pull + ISP + Split Observer Interfaces)

Implements and verifies Exercises 8.6 and 8.7 from [DesignBook Chapter 8](https://github.com/prmr/DesignBook/blob/master/exercises/e-chapter8.md) (Martin P. Robillard) in Java 17 with JUnit 5.

## Packages

- **`common`**: `Day`, `Show` (with Null Object support `isNull()` and `copy()`), `Movie`, `Concert`.
- **`ex86` (Exercise 8.6 — Push Data-Flow, Single Observer Interface)**:
  - `Program`, `ProgramObserver` (`showAdded(Show, Day)`, `showRemoved(Show, Day)`, `programCleared()`), `ConcreteProgramObserver`, `Exercise86Demo`.
- **`ex87` (Exercise 8.7 — Pull Data-Flow, Two Observer Interfaces, ISP)**:
  - `Program implements Iterable<Show>` (unmodifiable Monday–Sunday iteration), `ProgramAdditionObserver`, `ProgramRemovalObserver`, `ConcreteAdditionObserver`, `ConcreteRemovalObserver`, `ConcreteFullProgramObserver`, `Exercise87Demo`.

## Run Tests

```shell
mvn test
```
