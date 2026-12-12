package com.zackbiehl.connectfour.theme;

/// Pattern 1: Abstract Factory start
// This concrete factory creates the matching Hanukkah theme and board style.
// It provides the same factory operations as the Christmas factory.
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
// Pattern 1: Abstract Factory end