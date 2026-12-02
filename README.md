# Connect Four: Holiday Edition

**Author:** Zack Biehl  
**Language/UI:** Java 25 and Swing  
**Game:** Two players take turns dropping pieces into a seven-column Connect Four board. The first player to connect four horizontally, vertically, or diagonally wins. Players will be able to choose a Christmas or Hanukkah theme.

## Project status

Fully complete and implemnted, the only thing that could use polish is the main menu

## Running the tests and the app

Uses Gradle through the included wrapper, so nothing needs to be installed except JDK 25:

```text
.\gradlew.bat test
.\gradlew.bat run
```

## Source layout

```text
src/main/java/com/zackbiehl/connectfour/
  app/Main.java                 entry point
  model/Board.java              6x7 grid, drops and stacks pieces
  model/Piece.java              EMPTY, PLAYER_ONE, PLAYER_TWO
  model/Game.java               subject that notifies observers
  model/GameObserver.java       observer interface
  theme/ThemeStrategy.java      strategy interface
  theme/ChristmasTheme.java     strategy implementation
  theme/HanukkahTheme.java      strategy implementation
  theme/ThemeFactory.java       factory (skeleton)
  theme/ThemeId.java            CHRISTMAS, HANUKKAH
  ui/MainMenuFrame.java         placeholder Swing window
src/test/java/com/zackbiehl/connectfour/
  model/BoardTest.java, model/GameTest.java, theme/ThemeStrategyTest.java
```

## Design patterns

1. **Strategy**
   - **Where:** `theme` package. `ThemeStrategy` is implemented by `ChristmasTheme` and `HanukkahTheme`.
   - **How:** The UI only talks to `ThemeStrategy` and never checks which holiday was chosen, so themes are used polymorphically with no if/else branching.
2. **Factory**
   - **Where:** `ThemeFactory` in the `theme` package, used by the main menu.
   - **How:** The menu passes a `ThemeId` to `create()`, which returns the matching `ThemeStrategy`. Only the factory knows the concrete theme classes, so the UI and game depend only on the interface. (Logic still to come.)
3. **Observer**
   - **Where:** `model` package. `Game` is the subject and `GameObserver` is the interface; the Swing board and status display will be the observers.
   - **How:** Observers register with `Game` and are told after every move, so the UI can redraw without the model knowing anything about Swing.

## Other OO principles

- **Dependency injection:** `Game` receives its `Board` through its constructor.
- **Coding to abstractions:** `Game` depends on `GameObserver`; UI code will depend on `ThemeStrategy`.
- **Polymorphism:** both themes are used through the `ThemeStrategy` interface.

## Planned tests

Already covered: dropping into an empty column, stacking, full and invalid columns, observer notification, and both themes through the shared interface. Planned: turn order, horizontal/vertical/diagonal wins, a draw, and the factory.

