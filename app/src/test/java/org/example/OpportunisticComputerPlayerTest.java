package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Random;

public class OpportunisticComputerPlayerTest {
    // Tests that the first move is always a corner
    @Test
    public void testFirstMoveChoosesCorner() {
        TicTacToeBoard b = new TicTacToeBoard();
        OpportunisticComputerPlayer cpu =
                new OpportunisticComputerPlayer('X', new Random(1));
        int move = cpu.chooseMove(b);
        assertTrue(move == 1 || move == 3 || move == 7 || move == 9,
                "First move should be a corner.");
    }

    // Tests that the second move takes the center if it's available
    @Test
    public void testSecondMoveTakesCenterIfAvailable() {
        TicTacToeBoard b = new TicTacToeBoard();
        // First move by opponent
        b.mark(1, 'X');
        OpportunisticComputerPlayer cpu =
                new OpportunisticComputerPlayer('O', new Random(1));
        int move = cpu.chooseMove(b);
        assertEquals(5, move, "Second move should take center if available.");
    }

    // Tests that the computer takes a winning move if available
    @Test
    public void testTakesWinningMoveOverBlocking() {
        TicTacToeBoard b = new TicTacToeBoard();
        // X is computer, has chance to win on cell 3
        b.mark(1, 'X');
        b.mark(4, 'O');
        b.mark(2, 'X');
        b.mark(5, 'O');
        OpportunisticComputerPlayer cpu =
                new OpportunisticComputerPlayer('X', new Random(1));
        int move = cpu.chooseMove(b);
        assertEquals(3, move, "Computer should take winning move.");
    }

    // Tests that the computer blocks opponent's winning move if it can't win
    @Test
    public void testBlocksOpponentWinningMove() {
        TicTacToeBoard b = new TicTacToeBoard();
        // O is computer, X about to win in column 1
        b.mark(1, 'X');
        b.mark(4, 'X');
        OpportunisticComputerPlayer cpu =
                new OpportunisticComputerPlayer('O', new Random(1));
        int move = cpu.chooseMove(b);
        assertEquals(7, move, "Computer should block opponent's winning move.");
    }

    // Tests that if no winning or blocking move, it picks a random available cell
    @Test
    public void testRandomMoveIsOnEmptyCell() {
        TicTacToeBoard b = new TicTacToeBoard();
        b.mark(1, 'X');
        b.mark(5, 'O');
        b.mark(9, 'X');
        OpportunisticComputerPlayer cpu =
                new OpportunisticComputerPlayer('O', new Random(2));
        int move = cpu.chooseMove(b);
        assertTrue(move >= 1 && move <= 9, "Move should be within board range.");
        assertTrue(b.isCellFree(move), "Random move should be on a free cell.");
    }
}
