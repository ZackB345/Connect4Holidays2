package com.zackbiehl.connectfour.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Observer subject. Turn order and win detection will be added later.
 *
 * Dependency injection: the Board is passed in through the constructor
 * instead of being created here.
 */
public class Game {
    private final Board board;
    private Piece currentPlayer = Piece.PLAYER_ONE;
    private Piece winner = Piece.EMPTY;
    private boolean draw = false;
    
    /// Pattern 3: Observer start
    // Game is the subject; it keeps a list of observers to notify about moves.
    private final List<GameObserver> observers = new ArrayList<>();
    // Pattern 3: Observer end

    /// Pattern 4: State start
    // Game delegates move behavior to its current state. PlayingState accepts
    // moves; GameOverState rejects them. A win or draw changes the state.
    private GameState state = new PlayingState();

    private interface GameState {
        void play(int column);
    }


    private class PlayingState implements GameState {
        public void play(int column) {
            Piece playedPiece = currentPlayer;
            int row = board.drop(column, playedPiece);

            if (board.hasWon(row, column, playedPiece)) {
                winner = playedPiece;
                state = new GameOverState();
            } else if(board.isFull()){
                draw = true;
                state = new GameOverState();
            }else if (currentPlayer == Piece.PLAYER_ONE) {
                currentPlayer = Piece.PLAYER_TWO;
            } else {
                currentPlayer = Piece.PLAYER_ONE;
            }

            /// Pattern 3: Observer start
            // Notify every registered observer after the move and state update.
            for (GameObserver observer : observers) {
                observer.onMoveMade(row, column, playedPiece);
            }
            // Pattern 3: Observer end
        }
    }

    private class GameOverState implements GameState {
        @Override
        public void play(int column) {
            throw new IllegalStateException("The game is over.");
        }
    }
    // Pattern 4: State end

    public Game(Board board) {
        this.board = board;
    }

    /// Pattern 3: Observer start
    // UI components subscribe through the observer interface, not a Swing type.
    public void addObserver(GameObserver observer) {
        observers.add(observer);
    }
    // Pattern 3: Observer end

    public Piece getWinner() {
        return winner;
    }

    public boolean isDraw() {
        return draw;
    }

    /// Pattern 4: State start
    // The active state decides what playing a move means at this point.
    public void play(int column) {
        state.play(column);
    }
    // Pattern 4: State end


}
