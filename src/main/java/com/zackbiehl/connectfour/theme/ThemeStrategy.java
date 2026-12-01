package com.zackbiehl.connectfour.theme;

import java.awt.Color;

/**
 * PATTERN: Strategy.
 *
 * WHERE: theme package. ChristmasTheme and HanukkahTheme implement this interface.
 * HOW: The UI only talks to ThemeStrategy and never checks which holiday was chosen,
 * so themes are used polymorphically and can be swapped without if/else branching.
 */
public interface ThemeStrategy {
    String getName();

    Color getPlayerOneColor();

    Color getPlayerTwoColor();
    
    Color getGhostColor();

    Color getGhostHighlightColor();
}
