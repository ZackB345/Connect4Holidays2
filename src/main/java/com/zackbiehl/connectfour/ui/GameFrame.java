package com.zackbiehl.connectfour.ui;

import com.zackbiehl.connectfour.model.Board;
import com.zackbiehl.connectfour.model.Game;
import com.zackbiehl.connectfour.theme.ThemeFactory;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import com.zackbiehl.connectfour.model.Piece;
import javax.swing.JButton;

public final class GameFrame {
    private final JFrame frame;

    public GameFrame(ThemeFactory factory) {
        frame = new JFrame("Connect Four: Holiday Edition");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 750);
        frame.setLocationRelativeTo(null);

        JLabel title = new JLabel(
                "Connect 4 " + factory.createTheme().getName(),
                SwingConstants.CENTER
        );
        title.setFont(new Font("SansSerif", Font.BOLD, 24));

        JLabel result = new JLabel(" ", SwingConstants.CENTER);
        result.setFont(new Font("SansSerif", Font.BOLD, 28));

        JPanel heading = new JPanel(new GridLayout(2, 1));
        heading.add(title);
        heading.add(result);

        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(factory.createBoardStyle().getBoardColor());
        heading.setBackground(background.getBackground());
        Board gameBoard = new Board();
        Game game = new Game(gameBoard);

        BoardPanel board = new BoardPanel(background.getBackground(), factory.createTheme(), gameBoard, game);

        JButton playAgain = new JButton("Play Again");
        JButton mainMenu = new JButton("Main Menu");

        JPanel buttons = new JPanel();
        buttons.add(playAgain);
        buttons.add(mainMenu);
        buttons.setVisible(false);

        playAgain.addActionListener(e -> {
            new GameFrame(factory).display();
            frame.dispose();
        });

        mainMenu.addActionListener(e -> {
            new MainMenuFrame().display();
            frame.dispose();
        });

        frame.add(buttons, BorderLayout.SOUTH);
        
        game.addObserver((row, column, piece) -> {
            if (game.getWinner() == Piece.PLAYER_ONE) {
                result.setText("Player 1 wins!");
            } else if (game.getWinner() == Piece.PLAYER_TWO) {
                result.setText("Player 2 wins!");
            }else if (game.isDraw()){
                result.setText("It's a draw!");
            }
            if (game.getWinner() != Piece.EMPTY || game.isDraw()) {
                buttons.setVisible(true);
            }
        });

        GridBagConstraints position = new GridBagConstraints();
        position.weighty = 1;
        position.anchor = GridBagConstraints.SOUTH;
        position.insets = new Insets(0, 0, 20, 0);
        background.add(board, position);

        frame.add(heading, BorderLayout.NORTH);
        frame.add(background, BorderLayout.CENTER);
    }

    public void display() {
        frame.setVisible(true);
    }
}