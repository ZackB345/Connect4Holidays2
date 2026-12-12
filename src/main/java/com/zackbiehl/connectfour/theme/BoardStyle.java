package com.zackbiehl.connectfour.theme;

import java.awt.Color;

/// Pattern 1: Abstract Factory start
// BoardStyle is one of the product interfaces returned by ThemeFactory.
public interface BoardStyle {
    Color getBoardColor();
}
// Pattern 1: Abstract Factory end