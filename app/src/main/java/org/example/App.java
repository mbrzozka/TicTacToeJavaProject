package org.example;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class App {
  // Track game stats
  private static class GameStats {
    int xWins;
    int oWins;
    int ties;
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    TicTacToeBoard board = new TicTacToeBoard();
    GameStats stats = new GameStats();
    System.out.println("Welcome to TicTacToe");
    boolean play = true;
    // Track who starts each round
    char startingPlayer = 'X';
    while (play) {
      char winner = playRound(sc, board, startingPlayer);
      updateStats(stats, winner);
      startingPlayer = TurnManager.nextStarter(winner, startingPlayer);
      printGameLog(stats);
      play = askToPlayAgain(sc);
    }
    // Save game log to disk
    saveGameLog(stats.xWins, stats.oWins, stats.ties);
    System.out.println("Goodbye!");
    sc.close();
  }

  // Returns X if X wins, O if O wins, blank if tie
  private static char playRound(Scanner sc, TicTacToeBoard board, char startingPlayer) {
    board.reset();
    char player = startingPlayer;
    while (true) {
      System.out.println(board.toString());
      int cell = readCell(sc, player);
      if (!board.mark(cell, player)) {
        System.out.println("Invalid move, try again.");
        continue;
      }
      char winner = board.checkWinner();
      if (winner == 'X' || winner == 'O') {
        System.out.println(board.toString());
        System.out.println("Player " + winner + " wins!");
        return winner;
      }
      if (board.isFull()) {
        System.out.println(board.toString());
        System.out.println("It's a draw!");
        return ' ';
      }
      player = (player == 'X') ? 'O' : 'X';
    }
  }

  // Reads a cell number from the user, keeps prompting until valid
  private static int readCell(Scanner sc, char player) {
    while (true) {
      System.out.println("Player " + player + ", enter a cell number 1 through 9:");
      String input = sc.nextLine().trim();
      try {
        return Integer.parseInt(input);
      }
      catch (Exception e) {
        System.out.println("Invalid input, try again.");
      }
    }
  }

  // Updates the game stats based on the winner of the round
  private static void updateStats(GameStats stats, char winner) {
    if (winner == 'X') {
      stats.xWins++;
    }
    else if (winner == 'O') {
      stats.oWins++;
    }
    else {
      stats.ties++;
    }
  }

  // Prints the current game log to the console
  private static void printGameLog(GameStats stats) {
    System.out.println("\n===== GAME LOG =====");
    System.out.println("X Wins: " + stats.xWins);
    System.out.println("O Wins: " + stats.oWins);
    System.out.println("Ties:   " + stats.ties);
    System.out.println("====================\n");
  }

  // Asks the user if they want to play again, returns true if yes, false if no
  private static boolean askToPlayAgain(Scanner sc) {
    while (true) {
      System.out.println("Play again? (y/n)");
      String again = sc.nextLine().trim();
      if (again.equalsIgnoreCase("y")) {
        return true;
      }
      if (again.equalsIgnoreCase("n")) {
        return false;
      }
      System.out.println("Invalid input, enter y or n.");
    }
  }

  // Saves the game log to a file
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