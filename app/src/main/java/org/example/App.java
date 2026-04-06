package org.example;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class App {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    TicTacToeBoard board = new TicTacToeBoard();
    System.out.println("Welcome to TicTacToe");
    boolean play = true;
    // Game log counters
    int xWins = 0;
    int oWins = 0;
    int ties = 0;
    // Track who starts each round
    char startingPlayer = 'X';
    while (play) {
      board.reset();
      char player = startingPlayer;
      boolean gameOver = false;
      while (!gameOver) {
        System.out.println(board.toString());
        System.out.println("Player " + player + ", enter a cell number 1 through 9:");
        String input = sc.nextLine().trim();
        int cell;
        try {
          cell = Integer.parseInt(input);
        }
        catch (Exception e) {
          System.out.println("Invalid input, try again.");
          continue;
        }
        boolean ok = board.mark(cell, player);
        if (!ok) {
          System.out.println("Invalid move, try again.");
          continue;
        }
        char winner = board.checkWinner();
        if (winner == 'X' || winner == 'O') {
          System.out.println(board.toString());
          System.out.println("Player " + winner + " wins!");
          gameOver = true;
          if (winner == 'X') xWins++;
          else oWins++;
          // Loser goes first next round
          startingPlayer = (winner == 'X') ? 'O' : 'X';
        }
        else if (board.isFull()) {
          System.out.println(board.toString());
          System.out.println("It's a draw!");
          gameOver = true;
          ties++;
          // On a tie, alternate who starts
          startingPlayer = (startingPlayer == 'X') ? 'O' : 'X';
        }
        else {
          // Switch players
          player = (player == 'X') ? 'O' : 'X';
        }
      }
      // Print game log after each round
      System.out.println("\n===== GAME LOG =====");
      System.out.println("X Wins: " + xWins);
      System.out.println("O Wins: " + oWins);
      System.out.println("Ties:   " + ties);
      System.out.println("====================\n");
      // Ask to play again
      while (true) {
        System.out.println("Play again? (y/n)");
        String again = sc.nextLine().trim();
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
    // Save game log to disk
    saveGameLog(xWins, oWins, ties);
    System.out.println("Goodbye!");
    sc.close();
  }
  
  private static void saveGameLog(int xWins, int oWins, int ties) {
    try (FileWriter writer = new FileWriter("tictactoe_log.txt")) {
      writer.write("===== TIC TAC TOE GAME LOG =====\n");
      writer.write("X Wins: " + xWins + "\n");
      writer.write("O Wins: " + oWins + "\n");
      writer.write("Ties:   " + ties + "\n");
      writer.write("================================\n");
      System.out.println("Game log saved to tictactoe_log.txt");
    }
    catch (IOException e) {
      System.out.println("Error saving game log.");
    }
  }
}