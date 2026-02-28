package org.example;

public class TicTacToeBoard {
    private char[] board = new char[9];
    // Initialize board with cells 1 through 9
    public TicTacToeBoard() {
        for (int i = 0; i < 9; i++) {
            board[i] = (char)('1' + i);
        }
    }
    // Reset the board to default state
    public void reset() {
        for (int i = 0; i < 9; i++) {
            board[i] = (char)('1' + i);
        }
    }
    // Mark a cell with current player's symbol
    public boolean mark(int cell, char player) {
        if (cell < 1 || cell > 9) {
            return false;
        }
        int index = cell - 1;
        if (board[index] == 'X' || board[index] == 'O') {
            return false;
        }
        board[index] = player;
        return true;
    }
    // Loop through each cell to check if the board is full
    public boolean isFull() {
        for (int i = 0; i < 9; i++) {
            if (board[i] != 'X' && board[i] != 'O') {
                return false;
            }
        }
        return true;
    }
    // Check all winning combinations for a winner
    public char checkWinner() {
        // Rows
        if (board[0] == board[1] && board[1] == board[2]) return board[0];
        if (board[3] == board[4] && board[4] == board[5]) return board[3];
        if (board[6] == board[7] && board[7] == board[8]) return board[6];
        // Columns
        if (board[0] == board[3] && board[3] == board[6]) return board[0];
        if (board[1] == board[4] && board[4] == board[7]) return board[1];
        if (board[2] == board[5] && board[5] == board[8]) return board[2];
        // Diagonals
        if (board[0] == board[4] && board[4] == board[8]) return board[0];
        if (board[2] == board[4] && board[4] == board[6]) return board[2];
        // No winning combination executes the following:
        return ' ';
    }
    // Return a string version of the board
    public String toString() {
        String s = "";
        s += " " + board[0] + " | " + board[1] + " | " + board[2] + "\n";
        s += "---+---+---\n";
        s += " " + board[3] + " | " + board[4] + " | " + board[5] + "\n";
        s += "---+---+---\n";
        s += " " + board[6] + " | " + board[7] + " | " + board[8] + "\n";
        return s;
    }
}