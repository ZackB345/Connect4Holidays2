package com.zackbiehl.connectfour.model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GameTest {
    @Test
    void observersAreNotifiedOfEachMove() {
        Game game = new Game(new Board());
        List<String> events = new ArrayList<>();
        game.addObserver((row, column, piece) -> events.add(piece + "@" + row + "," + column));

        game.play(3);
        game.play(3);

        assertEquals(List.of("PLAYER_ONE@0,3", "PLAYER_TWO@1,3"), events);
    }

    @Test
    void playerOneWinsAndGameStops() {
        Board board = new Board();
        Game game = new Game(board);

        game.play(0); // Player 1
        game.play(1); // Player 2
        game.play(0);
        game.play(1);
        game.play(0);
        game.play(1);
        game.play(0); // Player 1 has four vertically

        assertEquals(Piece.PLAYER_ONE, game.getWinner());
        assertThrows(IllegalStateException.class, () -> game.play(2));
        assertEquals(Piece.EMPTY, board.getPiece(0, 2));
    }
}
