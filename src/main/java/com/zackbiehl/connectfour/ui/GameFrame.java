package com.zackbiehl.connectfour.ui;

import com.zackbiehl.connectfour.model.Board;
import com.zackbiehl.connectfour.model.Game;
import com.zackbiehl.connectfour.model.Piece;
import com.zackbiehl.connectfour.theme.ThemeFactory;
import com.zackbiehl.connectfour.theme.ThemeStrategy;

import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Optional;
import java.util.List;

public final class GameFrame {
    private final JFrame frame;
    private record LoadedDecoration(
        ThemeStrategy.Decoration settings,
        BufferedImage image
    ) {}
    public GameFrame(ThemeFactory factory) {
        frame = new JFrame("Connect Four: Holiday Edition");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 750);
        frame.setLocationRelativeTo(null);

        ThemeStrategy theme = factory.createTheme();
        JLabel title = new JLabel(
                "Connect 4 " + theme.getName(),
                SwingConstants.CENTER
        );
        title.setFont(new Font("SansSerif", Font.BOLD, 24));

        JLabel result = new JLabel(" ", SwingConstants.CENTER);
        result.setFont(new Font("SansSerif", Font.BOLD, 28));

        JPanel heading = new JPanel(new GridLayout(2, 1));
        heading.add(title);
        heading.add(result);

        Board gameBoard = new Board();
        Game game = new Game(gameBoard);

        BoardPanel board = new BoardPanel(
                factory.createBoardStyle().getBoardColor(),
                theme,
                gameBoard,
                game
        );
        board.setOpaque(false);

        Optional<BufferedImage> roomImage = theme.getBackgroundImage().map(this::loadImage);
        List<LoadedDecoration> decorations = theme.getDecorations().stream()
            .map(item -> {
                BufferedImage image = loadImage(item.path());
                if (item.twoSides()) {
                    image = theme.colorLights(image);
                }
                return new LoadedDecoration(item, image);
            })
            .toList();

        JPanel background = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                roomImage.ifPresent(image ->
                        g.drawImage(image, 0, 0, getWidth(), getHeight(), null));

                for (LoadedDecoration decoration : decorations) {
                    BufferedImage image = decoration.image();
                    ThemeStrategy.Decoration settings = decoration.settings();
                    if(settings.twoSides()){
                        int leftWidth = getWidth()/2;
                        int rightWidth = getWidth() - leftWidth;

                        int leftHeight = leftWidth * image.getHeight() / image.getWidth();
                        int rightHeight = rightWidth * image.getHeight() / image.getWidth();

                        g.drawImage(image, 0, 0, leftWidth, leftHeight, null);
                        g.drawImage(image, leftWidth, 0, rightWidth, rightHeight, null);
                        continue;
                    }

                    int height = (int) (getHeight() * settings.height());
                    int width = height * image.getWidth() / image.getHeight();
                    int x = board.getX() + (int) (board.getWidth() * settings.boardPosition()) + settings.offsetX() - width / 2;
                    int y;
                    if (settings.bottom()) {
                        y = getHeight() - height;
                    } else if (settings.ceiling()) {
                        y = -height / 4;
                    } else {
                        y = board.getHeight() - 20 - height;
                    }
                    y += settings.offsetY();
                    g.drawImage(image, x, y, width, height, null);
                }
            }
        };

        background.setBackground(factory.createBoardStyle().getBoardColor());
        heading.setBackground(background.getBackground());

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
            } else if (game.isDraw()) {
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

    private BufferedImage loadImage(String path) {
        try {
            BufferedImage image = ImageIO.read(new File(path));

            if (image == null) {
                throw new IllegalStateException("Unsupported image: " + path);
            }

            return image;
        } catch (IOException e) {
            throw new IllegalStateException("Could not load image: " + path, e);
        }
    }

    public void display() {
        frame.setVisible(true);
    }
}