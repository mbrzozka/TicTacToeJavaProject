package org.example;

//This class manages order of turns based on the outcome of the previous game
public class TurnManager {
    public static char nextStarter(char winner, char previousStarter) {
        if (winner == 'X') return 'O';
        if (winner == 'O') return 'X';
        return (previousStarter == 'X') ? 'O' : 'X'; // tie
    }
}
