package com.zackbiehl.connectfour.theme;
import java.awt.Color;

public interface ThemeFactory {
    ThemeStrategy createTheme();

    BoardStyle createBoardStyle();
}
