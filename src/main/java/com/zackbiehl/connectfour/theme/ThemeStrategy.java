package com.zackbiehl.connectfour.theme;

import java.awt.Color;
import java.util.List;
import java.util.Optional;
import java.awt.image.BufferedImage;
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

    default Optional<String> getBackgroundImage() {
        return Optional.empty();
    }

    record Decoration(
            String path,
            double height,
            double boardPosition,
            int offsetX,
            boolean ceiling,
            boolean twoSides,
            int offsetY,
            boolean bottom
    ) {}

    default List<Decoration> getDecorations() {
        return List.of();
    }

    default BufferedImage colorLights(BufferedImage image) {
        return image;
    }

}
