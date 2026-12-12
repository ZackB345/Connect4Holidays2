package com.zackbiehl.connectfour.theme;

import java.awt.Color;
import java.util.List;
import java.util.Optional;

/// Pattern 2: Strategy start
// ChristmasTheme is one concrete strategy: it supplies Christmas colors,
// background, and decorations through the ThemeStrategy interface.
public class ChristmasTheme implements ThemeStrategy {
    @Override
    public String getName() {
        return "Christmas";
    }
    @Override
    public Color getPlayerOneColor() {
        return Color.RED;
    }

    @Override
    public Color getPlayerTwoColor() {
        return Color.GREEN;
    }

    @Override
    public Color getGhostColor() {
        return new Color(100, 100, 100, 100);
    }

    @Override
    public Color getGhostHighlightColor() {
        return new Color(40, 150, 70, 180);
    }

    @Override
    public Optional<String> getBackgroundImage() {
        return Optional.of("images/background.png");
    }

    @Override
    public List<Decoration> getDecorations() {
        return List.of(
                new Decoration("images/table1.png", 0.75, 0.5, 0, false, false, 50,true),
                new Decoration("images/Tree.png", 0.95, 0.0, -220, false,false, 0,false),
                
                new Decoration("images/lights3.png", 0.50, 0.5, 0, true,true, 0,false),
                new Decoration("images/mistleToe.png", 0.35, 0.5, 0, true,false,0,false)
                
                    
        );
    }
}
// Pattern 2: Strategy end
