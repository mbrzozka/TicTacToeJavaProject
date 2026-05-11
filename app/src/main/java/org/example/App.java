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
    // Create new instances of Scanner, TicTacToeBoard, and GameStats
    Scanner sc = new Scanner(System.in);
    TicTacToeBoard board = new TicTacToeBoard();
    GameStats stats = new GameStats();
    System.out.println("Welcome to TicTacToe");
    // Ask user to select game mode
    int mode = readGameMode(sc);
    boolean xIsComputer = false;
    boolean oIsComputer = false;
    if (mode == 1) {
      System.out.println("You chose Human vs Human.");
    } else if (mode == 2) {
      System.out.println("Great! The computer will go second.");
      oIsComputer = true;
    } else if (mode == 3) {
      System.out.println("Great! The computer will go first.");
      xIsComputer = true;
    }
    // Create computer player instances if needed
    OpportunisticComputerPlayer xComputer =
        xIsComputer ? new OpportunisticComputerPlayer('X') : null;
    OpportunisticComputerPlayer oComputer =
        oIsComputer ? new OpportunisticComputerPlayer('O') : null;
    // Main game loop
    boolean play = true;
    // Track who starts each round
    char startingPlayer = 'X';
    while (play) {
      char winner = playRound(sc, board, startingPlayer,
                              xIsComputer, oIsComputer,
                              xComputer, oComputer);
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

  // This method prompts the user to select a game mode and validates the input
  private static int readGameMode(Scanner sc) {
    while (true) {
      System.out.println();
      System.out.println("What kind of game would you like to play?");
      System.out.println();
      System.out.println("1. Human vs. Human");
      System.out.println("2. Human vs. Computer");
      System.out.println("3. Computer vs. Human");
      System.out.println();
      System.out.print("What is your selection? ");
      String input = sc.nextLine().trim();
      try {
        int choice = Integer.parseInt(input);
        if (choice >= 1 && choice <= 3) {
          return choice;
        }
      } catch (NumberFormatException e) {
        // Fall through
      }
      System.out.println("Invalid selection! Please enter 1, 2, or 3.");
    }
  }

  // Returns X if X wins, O if O wins, blank if tie
  private static char playRound(Scanner sc,
                                TicTacToeBoard board,
                                char startingPlayer,
                                boolean xIsComputer,
                                boolean oIsComputer,
                                OpportunisticComputerPlayer xComputer,
                                OpportunisticComputerPlayer oComputer) {
    board.reset();
    char player = startingPlayer;
    while (true) {
      System.out.println(board.toString());
      int cell;
      boolean isComputer = (player == 'X') ? xIsComputer : oIsComputer;
      if (isComputer) {
        OpportunisticComputerPlayer cpu =
            (player == 'X') ? xComputer : oComputer;
        cell = cpu.chooseMove(board);
        System.out.println("Computer " + player + " chooses cell " + cell);
      } else {
        cell = readCell(sc, player);
      }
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
    System.out.print(formatGameLog(stats.xWins, stats.oWins, stats.ties));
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

  // Formats the game log as a string for display
  static String formatGameLog(int xWins, int oWins, int ties) {
    return "===== GAME LOG =====\n" +
           "X Wins: " + xWins + "\n" +
           "O Wins: " + oWins + "\n" +
           "Ties:   " + ties + "\n" +
           "====================\n";
  }

  // Saves the game log to a file
  private static void saveGameLog(int xWins, int oWins, int ties) {
    try (FileWriter writer = new FileWriter("tictactoe_log.txt")) {
      writer.write(formatGameLog(xWins, oWins, ties));
      writer.write("================================\n");
      System.out.println("Game log saved to tictactoe_log.txt");
    }
    catch (IOException e) {
      System.out.println("Error saving game log.");
    }
  }
}
