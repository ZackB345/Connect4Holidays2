package com.zackbiehl.connectfour.theme;

import java.awt.Color;

/// Pattern 1: Abstract Factory start
// This is the Christmas implementation of the BoardStyle product.
public class ChristmasBoardStyle implements BoardStyle {
    @Override
    public Color getBoardColor() {
        return new Color(250, 245, 230);
    }
}
// Pattern 1: Abstract Factory end