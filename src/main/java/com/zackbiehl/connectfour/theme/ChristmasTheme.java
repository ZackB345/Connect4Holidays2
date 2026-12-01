package com.zackbiehl.connectfour.theme;

import java.awt.Color;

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
}
