package com.zackbiehl.connectfour.theme;

import org.junit.jupiter.api.Test;

import java.awt.Color;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ThemeFactoryTest {
    @Test
    void christmasFactoryCreatesMatchingProducts() {
        ThemeFactory factory = new ChristmasThemeFactory();

        assertEquals("Christmas", factory.createTheme().getName());
        assertEquals(new Color(250, 245, 230), factory.createBoardStyle().getBoardColor());
    }

    @Test
    void hanukkahFactoryCreatesMatchingProducts() {
        ThemeFactory factory = new HanukkahThemeFactory();

        assertEquals("Hanukkah", factory.createTheme().getName());
        assertEquals(Color.WHITE, factory.createTheme().getPlayerTwoColor());
        assertEquals(new Color(180, 205, 225), factory.createBoardStyle().getBoardColor());
    }
}