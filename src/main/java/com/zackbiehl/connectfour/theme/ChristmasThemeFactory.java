package com.zackbiehl.connectfour.theme;

/// Pattern 1: Abstract Factory start
// This concrete factory creates the matching Christmas theme and board style.
// Callers can use it through ThemeFactory without constructing the products.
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
// Pattern 1: Abstract Factory end