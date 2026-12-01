package com.zackbiehl.connectfour.theme;

public class HanukkahThemeFactory implements ThemeFactory {
    @Override
    public ThemeStrategy createTheme() {
        return new HanukkahTheme();
    }

    @Override
    public BoardStyle createBoardStyle() {
        return new HanukkahBoardStyle();
    }
}