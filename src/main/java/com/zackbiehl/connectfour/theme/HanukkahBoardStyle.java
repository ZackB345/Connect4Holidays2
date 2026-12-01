package com.zackbiehl.connectfour.theme;

import java.awt.Color;

public class HanukkahBoardStyle implements BoardStyle {
    @Override
    public Color getBoardColor() {
        return new Color(180, 205, 225);
    }
}