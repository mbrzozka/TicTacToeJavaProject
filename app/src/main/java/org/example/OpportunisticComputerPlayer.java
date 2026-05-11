package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class OpportunisticComputerPlayer {
    private final char symbol;
    private final char opponentSymbol;
    private final Random random;

    public OpportunisticComputerPlayer(char symbol) {
        this(symbol, new Random());
    }

    // Constructor that allows inserting a Random instance for testing
    OpportunisticComputerPlayer(char symbol, Random random) {
        this.symbol = symbol;
        this.opponentSymbol = (symbol == 'X') ? 'O' : 'X';
        this.random = random;
    }

    public char getSymbol() {
        return symbol;
    }

    public int chooseMove(TicTacToeBoard board) {
        // First move: choose a corner
        if (board.isEmpty()) {
            int[] corners = {1, 3, 7, 9};
            List<Integer> availableCorners = new ArrayList<>();
            for (int c : corners) {
                if (board.isCellFree(c)) {
                    availableCorners.add(c);
                }
            }
            return pickRandom(availableCorners);
        }
        // Second move and center available
        if (board.getMarkCount() == 1 && board.isCellFree(5)) {
            return 5;
        }
        // Take winning move if available
        int winning = findWinningMove(board, symbol);
        if (winning != -1) {
            return winning;
        }
        // Block opponent's winning move
        int blocking = findWinningMove(board, opponentSymbol);
        if (blocking != -1) {
            return blocking;
        }
        // Random available spot
        List<Integer> available = new ArrayList<>();
        for (int cell = 1; cell <= 9; cell++) {
            if (board.isCellFree(cell)) {
                available.add(cell);
            }
        }
        return pickRandom(available);
    }
    
    // Helper method to find a winning move for a given player
    private int findWinningMove(TicTacToeBoard board, char player) {
        for (int cell = 1; cell <= 9; cell++) {
            if (board.wouldWinIfMarked(cell, player)) {
                return cell;
            }
        }
        return -1;
    }

    // Helper method to pick a random element from a list
    private int pickRandom(List<Integer> cells) {
        if (cells.isEmpty()) {
            return -1;
        }
        int idx = random.nextInt(cells.size());
        return cells.get(idx);
    }
}
