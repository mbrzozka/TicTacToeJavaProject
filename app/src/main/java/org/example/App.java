package org.example;

import java.util.Scanner;

public class App {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    TicTacToeBoard board = new TicTacToeBoard();
    System.out.println("Welcome to TicTacToe");
    boolean play = true;
    while (play) {
      board.reset();
      char player = 'X';
      boolean gameOver = false;
      while (!gameOver) {
        System.out.println(board.toString());
        System.out.println("Player " + player + ", enter a cell number 1 through 9:");
        String input = sc.nextLine();
        int cell;
        // Try to parse the cell number input as an integer
        try {
          cell = Integer.parseInt(input);
        }
        // If the input cant be parsed, prompt the user to try again
        catch (Exception e) {
          System.out.println("Invalid input, try again.");
          continue;
        }
        // Try to mark the cell for the current player. If it's not a valid move, prompt 
        // the user to try again
        boolean ok = board.mark(cell, player);
        if (!ok) {
          System.out.println("Invalid move, try again.");
          continue;
        }
        // Check for a winner or a draw. If neither is true, switch to the other player
        char winner = board.checkWinner();
        if (winner == 'X' || winner == 'O') {
          System.out.println(board.toString());
          System.out.println("Player " + winner + " wins!");
          gameOver = true;
        } 
        else if (board.isFull()) {
          System.out.println(board.toString());
          System.out.println("It's a draw!");
          gameOver = true;
        }
        else {
          if (player == 'X') {
            player = 'O';
          }
          else {
            player = 'X';
          }
        }
      }
      // When game ends, prompt user to play again
      String again;
      while (true) {
        System.out.println("Play again? (y/n)");
        again = sc.nextLine().trim();
        if (again.equalsIgnoreCase("y")) {
          play = true;
          break;
        }
        if (again.equalsIgnoreCase("n")) {
          play = false;
          break;
        }
        System.out.println("Invalid input, enter y or n.");
      }
    }
    System.out.println("Goodbye!");
    sc.close();
  }
}