package com.zackbiehl.connectfour.theme;

import java.awt.Color;

/// Pattern 1: Abstract Factory start
// This is the Hanukkah implementation of the BoardStyle product.
public class HanukkahBoardStyle implements BoardStyle {
    @Override
    public Color getBoardColor() {
        return new Color(180, 205, 225);
    }
}
// Pattern 1: Abstract Factory end