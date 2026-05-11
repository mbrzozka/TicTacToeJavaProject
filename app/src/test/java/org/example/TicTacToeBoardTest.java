package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TicTacToeBoardTest {
    // Test that the initialized board actually contains cells 1 through 9
    @Test
    public void testInitialBoard() {
        TicTacToeBoard b = new TicTacToeBoard();
        String s = b.toString();
        assertTrue(s.contains("1"));
        assertTrue(s.contains("9"));
    }

    // Test that the mark method works and prevents overwriting
    @Test
    public void testMark() {
        TicTacToeBoard b = new TicTacToeBoard();
        assertTrue(b.mark(1, 'X'));
        assertFalse(b.mark(1, 'O')); // Already taken
    }

    // Test that the mark method returns false if cell number is out of range
    @Test
    public void testOutOfRange() {
        TicTacToeBoard b = new TicTacToeBoard();
        assertFalse(b.mark(0, 'X'));
        assertFalse(b.mark(10, 'X'));
    }

    // Test that checkWinner can recognize a winner in a row
    @Test
    public void testWinnerRow() {
        TicTacToeBoard b = new TicTacToeBoard();
        b.mark(1, 'X');
        b.mark(2, 'X');
        b.mark(3, 'X');
        assertEquals('X', b.checkWinner());
    }

    // Test that checkWinner can recognize a winner in a column
    @Test
    public void testWinnerColumn() {
        TicTacToeBoard b = new TicTacToeBoard();
        b.mark(1, 'O');
        b.mark(4, 'O');
        b.mark(7, 'O');
        assertEquals('O', b.checkWinner());
    }

    // Test that checkWinner can recognize a winner in a diagonal
    @Test
    public void testWinnerDiagonal() {
        TicTacToeBoard b = new TicTacToeBoard();
        b.mark(1,'X'); b.mark(5,'X'); b.mark(9,'X');
        assertEquals('X', b.checkWinner());
    }

    // Test that checkWinner can recognize a draw (board full)
    @Test
    public void testDraw() {
        TicTacToeBoard b = new TicTacToeBoard();
        b.mark(1,'X'); b.mark(2,'O'); b.mark(3,'X');
        b.mark(4,'X'); b.mark(5,'O'); b.mark(6,'O');
        b.mark(7,'O'); b.mark(8,'X'); b.mark(9,'X');
        assertTrue(b.isFull());
    }

    // Tests that the isEmpty method works correctly
    @Test
    public void testIsEmptyAndMarkCount() {
        TicTacToeBoard b = new TicTacToeBoard();
        assertTrue(b.isEmpty());
        assertEquals(0, b.getMarkCount());
        b.mark(1, 'X');
        assertFalse(b.isEmpty());
        assertEquals(1, b.getMarkCount());
    }

    // Tests that the isCellFree method works correctly
    @Test
    public void testIsCellFree() {
        TicTacToeBoard b = new TicTacToeBoard();
        assertTrue(b.isCellFree(1));
        b.mark(1, 'X');
        assertFalse(b.isCellFree(1));
        assertFalse(b.isCellFree(0));
        assertFalse(b.isCellFree(10));
    }

    // Tests that the wouldWinIfMarked method correctly identifies winning moves
    @Test
    public void testWouldWinIfMarked() {
        TicTacToeBoard b = new TicTacToeBoard();
        b.mark(1, 'X');
        b.mark(2, 'X');
        assertTrue(b.wouldWinIfMarked(3, 'X'));
        assertFalse(b.wouldWinIfMarked(3, 'O'));
    }
}
