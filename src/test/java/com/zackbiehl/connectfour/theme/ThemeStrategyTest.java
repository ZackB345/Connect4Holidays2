package com.zackbiehl.connectfour.theme;

import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ThemeStrategyTest {
    @Test
    void themesAreUsedThroughTheSameInterface() {
        List<ThemeStrategy> themes = List.of(new ChristmasTheme(), new HanukkahTheme());

        for (ThemeStrategy theme : themes) {
            assertNotEquals(theme.getPlayerOneColor(), theme.getPlayerTwoColor());
        }
    }

    @Test
    void eachThemeReportsItsOwnName() {
        assertEquals("Christmas", new ChristmasTheme().getName());
        assertEquals("Hanukkah", new HanukkahTheme().getName());
    }

    @Test
    void hanukkahLightColoringSwapsRedAndBlueAndPreservesAlphaAndGreen() {
        ThemeStrategy theme = new HanukkahTheme();
        BufferedImage image = new BufferedImage(2, 1, BufferedImage.TYPE_INT_ARGB);
        image.setRGB(0, 0, 0x7F123456);
        image.setRGB(1, 0, 0x00204060);

        assertSame(image, theme.colorLights(image));
        assertEquals(0x7F563412, image.getRGB(0, 0));
        assertEquals(0x00604020, image.getRGB(1, 0));
    }

    @Test
    void christmasLightColoringLeavesPixelsUnchanged() {
        ThemeStrategy theme = new ChristmasTheme();
        BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        image.setRGB(0, 0, 0x7F123456);

        assertSame(image, theme.colorLights(image));
        assertEquals(0x7F123456, image.getRGB(0, 0));
    }

    @Test
    void eachThemePlacesItsCenteredDecorationAfterTheTiledLights() {
        assertDecorationCoversLights(new ChristmasTheme(), "images/mistleToe.png");
        assertDecorationCoversLights(new HanukkahTheme(), "images/toplight.png");
    }

    private void assertDecorationCoversLights(ThemeStrategy theme, String decorationPath) {
        List<ThemeStrategy.Decoration> decorations = theme.getDecorations();
        int lightsIndex = -1;
        int coverIndex = -1;
        for (int i = 0; i < decorations.size(); i++) {
            ThemeStrategy.Decoration decoration = decorations.get(i);
            if (decoration.path().equals("images/lights3.png")) {
                lightsIndex = i;
                assertTrue(decoration.twoSides());
            }
            if (decoration.path().equals(decorationPath)) {
                coverIndex = i;
                assertTrue(decoration.ceiling());
                assertEquals(0.5, decoration.boardPosition());
            }
        }
        assertTrue(lightsIndex >= 0);
        assertTrue(coverIndex > lightsIndex);
    }
}
