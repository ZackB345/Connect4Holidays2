package com.zackbiehl.connectfour.theme;

import java.awt.Color;

public class ChristmasBoardStyle implements BoardStyle {
    @Override
    public Color getBoardColor() {
        return new Color(250, 245, 230);
    }
}