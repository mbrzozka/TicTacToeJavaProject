package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TurnManagerTest {
    // Test that if X wins, O starts next round
    @Test
    void testXWinsNextStarterIsO() {
        assertEquals('O', TurnManager.nextStarter('X', 'X'),
                "If X wins, O should start the next round.");
    }
    // Test that if O wins, X starts next round
    @Test
    void testOWinsNextStarterIsX() {
        assertEquals('X', TurnManager.nextStarter('O', 'O'),
                "If O wins, X should start the next round.");
    }
    // Test that if it's a tie and X started, O starts next round
    @Test
    void testTieAlternatesFromX() {
        assertEquals('O', TurnManager.nextStarter(' ', 'X'),
                "On a tie, starting player should alternate from X to O.");
    }
    // Test that if it's a tie and O started, X starts next round
    @Test
    void testTieAlternatesFromO() {
        assertEquals('X', TurnManager.nextStarter(' ', 'O'),
                "On a tie, starting player should alternate from O to X.");
    }
}