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
    
    private final List<GameObserver> observers = new ArrayList<>();

    // STATE PATTERN BEGINNING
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

            for (GameObserver observer : observers) {
                observer.onMoveMade(row, column, playedPiece);
            }
        }
    }

    private class GameOverState implements GameState {
        @Override
        public void play(int column) {
            throw new IllegalStateException("The game is over.");
        }
    }
    // STATE PATTERN END

    public Game(Board board) {
        this.board = board;
    }

    public void addObserver(GameObserver observer) {
        observers.add(observer);
    }

        public Piece getWinner() {
        return winner;
    }

    public boolean isDraw() {
        return draw;
    }

    public void play(int column) {
        state.play(column);
    }


}
