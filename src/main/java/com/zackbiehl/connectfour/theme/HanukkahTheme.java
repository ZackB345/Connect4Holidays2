package com.zackbiehl.connectfour.theme;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.List;
import java.util.Optional;

import com.zackbiehl.connectfour.theme.ThemeStrategy.Decoration;

/// Pattern 2: Strategy start
// HanukkahTheme is another strategy using the same interface, with its own
// colors, background, decorations, and light coloring.
public class HanukkahTheme implements ThemeStrategy {
    @Override
    public String getName() {
        return "Hanukkah";
    }
    @Override
    public Color getPlayerOneColor() {
        return Color.BLUE;
    }

    @Override
    public Color getPlayerTwoColor() {
        return Color.WHITE;
    }

    @Override
    public Color getGhostColor() {
        return new Color(100, 100, 100, 100);
    }

    @Override
    public Color getGhostHighlightColor() {
        return new Color(40, 110, 200, 180);
    }

    @Override
    public Optional<String> getBackgroundImage() {
        return Optional.of("images/familyguy.jpg");
    }

    @Override
    public List<Decoration> getDecorations(){
        return List.of(
            new Decoration("images/table3.png", .8, 0.0, 0, false, false, 300, true),
            new Decoration("images/lights3.png", 0.5, 0.5, 0, true,true, 0,false),
            new Decoration("images/toplight.png", 0.4, 0.5, 0, true, false, 0, false),
            new Decoration("images/menorah.png", 0.8, 0.0, -150, false, false, 150, false),
            new Decoration("images/dreidel.png", 0.2, 0.0, -75, false, false, 175, false),
            new Decoration("images/latkes.png", 0.4, 1.0, 150, false, false, 200, false)
            
        );
    }

    @Override
    public BufferedImage colorLights(BufferedImage image) {
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                int pixel = image.getRGB(x, y);

            // Swap red and blue, keeping green and transparency.
                int bluePixel = (pixel & 0xFF00FF00)
                    | ((pixel & 0x00FF0000) >>> 16)
                    | ((pixel & 0x000000FF) << 16);

                image.setRGB(x, y, bluePixel);
            }
        }
        return image;
    }
}
// Pattern 2: Strategy end
