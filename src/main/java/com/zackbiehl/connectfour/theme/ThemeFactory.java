package com.zackbiehl.connectfour.theme;
import java.awt.Color;

/// Pattern 1: Abstract Factory start
// This interface defines how to create a family of related products: a theme
// and a board style. Each holiday factory supplies matching versions of both.
public interface ThemeFactory {
    ThemeStrategy createTheme();

    BoardStyle createBoardStyle();
}
// Pattern 1: Abstract Factory end
