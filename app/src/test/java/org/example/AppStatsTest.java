package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class AppStatsTest {
    // Tests that the game log is formatted correctly
    @Test
    public void testFormatGameLog() {
        String expected =
            "===== GAME LOG =====\n" +
            "X Wins: 2\n" +
            "O Wins: 1\n" +
            "Ties:   3\n" +
            "====================\n";
        String actual = App.formatGameLog(2, 1, 3);
        assertEquals(expected, actual);
    }
}
