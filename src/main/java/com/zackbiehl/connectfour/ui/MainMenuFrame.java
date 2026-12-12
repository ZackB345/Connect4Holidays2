package com.zackbiehl.connectfour.ui;

import com.zackbiehl.connectfour.theme.ChristmasThemeFactory;
import com.zackbiehl.connectfour.theme.HanukkahThemeFactory;
import com.zackbiehl.connectfour.theme.ThemeFactory;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

public final class MainMenuFrame {
    private final JFrame frame;
    /// Pattern 1: Abstract Factory start
    // The menu holds the factory by its interface, allowing either holiday factory.
    private ThemeFactory themeFactory = new ChristmasThemeFactory();
    // Pattern 1: Abstract Factory end

    public MainMenuFrame() {
        frame = new JFrame("Connect Four: Holiday Edition");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(640, 480);
        frame.setLocationRelativeTo(null);

        JRadioButton christmas = new JRadioButton("Christmas", true);
        JRadioButton hanukkah = new JRadioButton("Hanukkah");

        ButtonGroup themes = new ButtonGroup();
        themes.add(christmas);
        themes.add(hanukkah);

        /// Pattern 1: Abstract Factory start
            // Select a concrete factory and pass it to the game to create matching products.
        christmas.addActionListener(e -> themeFactory = new ChristmasThemeFactory());
        hanukkah.addActionListener(e -> themeFactory = new HanukkahThemeFactory());

        JButton start = new JButton("Start Game");
        start.addActionListener(e -> {
            new GameFrame(themeFactory).display();
            frame.dispose();
        });
        // Pattern 1: Abstract Factory end

        JPanel content = new JPanel();
        content.add(christmas);
        content.add(hanukkah);
        content.add(start);
        frame.setContentPane(content);
    }

    public void display() {
        frame.setVisible(true);
    }
}