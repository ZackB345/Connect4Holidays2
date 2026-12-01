package com.zackbiehl.connectfour.model;

import java.util.Arrays;

public class Board {
    public static final int ROWS = 6;
    public static final int COLUMNS = 7;

    // Row 0 is the bottom of the board.
    private final Piece[][] grid = new Piece[ROWS][COLUMNS];

    public Board() {
        for (Piece[] row : grid) {
            Arrays.fill(row, Piece.EMPTY);
        }
    }

    /** Drops a piece into a column and returns the row it landed in. */
    public int drop(int column, Piece piece) {
        if (column < 0 || column >= COLUMNS) {
            throw new IllegalArgumentException("Invalid column: " + column);
        }
        for (int row = 0; row < ROWS; row++) {
            if (grid[row][column] == Piece.EMPTY) {
                grid[row][column] = piece;
                return row;
            }
        }
        throw new IllegalStateException("Column is full: " + column);
    }

    public boolean isColumnFull(int column) {
        return grid[ROWS - 1][column] != Piece.EMPTY;
    }

    public boolean isFull() {
        for (int column = 0; column < COLUMNS; column++) {
            if (!isColumnFull(column)) {
                return false;
            }
        }
        return true;
    }

    public Piece getPiece(int row, int column) {
        return grid[row][column];
    }

    public boolean hasWon(int row, int column, Piece piece) {
        return countLine(row, column, 0, 1, piece) >= 4
            || countLine(row, column, 1, 0, piece) >= 4
            || countLine(row, column, 1, 1, piece) >= 4
            || countLine(row, column, 1, -1, piece) >= 4;
    }

    private int countLine(int row, int column, int dRow, int dCol, Piece piece) {
        int count = 1;
        count += countDirection(row, column, dRow, dCol, piece);
        count += countDirection(row, column, -dRow, -dCol, piece);
        return count;
    }

    private int countDirection(int row, int column, int dRow, int dCol, Piece piece) {
        int count = 0;
        int r = row + dRow;
        int c = column + dCol;
        while (r >= 0 && r < ROWS && c >= 0 && c < COLUMNS && grid[r][c] == piece) {
            count++;
            r += dRow;
            c += dCol;
        }
        return count;
    }

}
