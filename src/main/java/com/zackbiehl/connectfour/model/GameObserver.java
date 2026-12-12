package com.zackbiehl.connectfour.model;

/**
 * PATTERN: Observer (interface).
 *

 */
/// Pattern 3: Observer start
// Observers implement this callback so Game can announce moves without
// depending on the specific UI components that react to them.
public interface GameObserver {
    void onMoveMade(int row, int column, Piece piece);
}
// Pattern 3: Observer end
