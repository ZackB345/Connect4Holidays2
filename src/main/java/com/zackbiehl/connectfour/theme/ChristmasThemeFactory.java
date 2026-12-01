package com.zackbiehl.connectfour.theme;

public class ChristmasThemeFactory implements ThemeFactory {
    @Override
    public ThemeStrategy createTheme() {
        return new ChristmasTheme();
    }

    @Override
    public BoardStyle createBoardStyle() {
        return new ChristmasBoardStyle();
    }
}