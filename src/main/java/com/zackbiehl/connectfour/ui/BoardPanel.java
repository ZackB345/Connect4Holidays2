package com.zackbiehl.connectfour.ui;

import com.zackbiehl.connectfour.model.Board;
import com.zackbiehl.connectfour.model.Game;
import com.zackbiehl.connectfour.model.Piece;
import com.zackbiehl.connectfour.theme.ThemeStrategy;

import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;

public class BoardPanel extends JPanel {
    private static final int CELL_SIZE = 70;
    private static final int TOP_SPACE = 85;
    private static final int PEG_HEIGHT = 20;

    private final Color holeColor;
    private final ThemeStrategy theme;
    private final Board board;
    private final Game game;
    private int hoveredColumn = -1;

    public BoardPanel(Color holeColor, ThemeStrategy theme, Board board, Game game) {
        this.holeColor = holeColor;
        this.theme = theme;
        this.board = board;
        this.game = game;
        /// Pattern 3: Observer start
        // Register an observer that repaints the board whenever Game reports a move.
        game.addObserver((row, column, piece) -> repaint());
        // Pattern 3: Observer end
        setBackground(holeColor);

        setPreferredSize(new Dimension(
                Board.COLUMNS * CELL_SIZE,
                TOP_SPACE + Board.ROWS * CELL_SIZE + PEG_HEIGHT
        ));

        MouseAdapter mouse = new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                hoveredColumn = ghostColumnAt(e.getX(), e.getY());
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hoveredColumn = -1;
                repaint();
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                int column = ghostColumnAt(e.getX(), e.getY());

                if (column != -1) {
                    if (game.getWinner() != Piece.EMPTY || game.isDraw()) {
                        JOptionPane.showMessageDialog(BoardPanel.this, "The game is over!");
                    } else if (board.isColumnFull(column)) {
                        JOptionPane.showMessageDialog(BoardPanel.this, "Column is full!");
                    } else {
                        game.play(column);
                    }
                }
            }
        };

        addMouseMotionListener(mouse);
        addMouseListener(mouse);
    }

    private int ghostColumnAt(int x, int y) {
        for (int column = 0; column < Board.COLUMNS; column++) {
            int centerX = column * CELL_SIZE + 35;
            int centerY = 35;
            int dx = x - centerX;
            int dy = y - centerY;

            if (dx * dx + dy * dy <= 30 * 30) {
                return column;
            }
        }
        return -1;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int boardWidth = Board.COLUMNS * CELL_SIZE;
        int boardHeight = Board.ROWS * CELL_SIZE;

        for (int column = 0; column < Board.COLUMNS; column++) {
            if (column == hoveredColumn) {
                g.setColor(theme.getGhostHighlightColor());
            } else {
                g.setColor(theme.getGhostColor());
            }
            g.fillOval(column * CELL_SIZE + 5, 5, 60, 60);
        }

        Area boardShape = new Area(new Rectangle(0, TOP_SPACE, boardWidth, boardHeight));

        for (int row = 0; row < Board.ROWS; row++) {
            for (int column = 0; column < Board.COLUMNS; column++) {
                int x = column * CELL_SIZE + 5;
                int y = TOP_SPACE + row * CELL_SIZE + 5;
                boardShape.subtract(new Area(new Ellipse2D.Double(x, y, 60, 60)));
            }
        }

        g.setColor(Color.BLACK);
        ((Graphics2D) g).fill(boardShape);

        g.fillRect(35, TOP_SPACE + boardHeight, 35, PEG_HEIGHT);
        g.fillRect(boardWidth - 70, TOP_SPACE + boardHeight, 35, PEG_HEIGHT);

        for (int row = 0; row < Board.ROWS; row++) {
            for (int column = 0; column < Board.COLUMNS; column++) {
                Piece piece = board.getPiece(row, column);
                int x = column * CELL_SIZE + 5;
                int screenRow = Board.ROWS - 1 - row;
                int y = TOP_SPACE + screenRow * CELL_SIZE + 5;

                if (piece != Piece.EMPTY) {
                    Color chipColor;

                    if (piece == Piece.PLAYER_ONE) {
                        chipColor = theme.getPlayerOneColor();
                    } else {
                        chipColor = theme.getPlayerTwoColor();
                    }

                    g.setColor(chipColor.equals(Color.WHITE)
                            ? new Color(220, 225, 230) : chipColor.darker());
                    g.fillOval(x, y, 60, 60);
                    g.setColor(chipColor);
                    g.fillOval(x + 4, y + 4, 52, 52);
                }
            }
        }
    }
}