package io; // Indicates that the StatsManager class belongs to the `io` package.

import java.io.FileWriter;
import java.io.IOException;

public class StatsManager {
    // Path to the file where statistics will be saved
    private final String filePath;

    // Constructor: initializes the file path
    public StatsManager(String filePath) {
        this.filePath = filePath;
    }

    /**
     * Writes a single game statistic entry to the file.
     * Each entry contains:
     * - username: the player’s name
     * - secretWord: the word that was supposed to be guessed
     * - attempts: number of attempts the player used
     * - win/loss: whether the player won or lost
     *
     * @param username   the player’s name
     * @param secretWord the word to guess
     * @param attempts   number of attempts taken
     * @param win        true if the player won, false if lost
     * @throws IOException if writing to the file fails
     */
    public void writeStat(String username, String secretWord, int attempts, boolean win) throws IOException {
        // Use try-with-resources to ensure FileWriter is closed automatically
        try (FileWriter writer = new FileWriter(filePath, true)) {
            // Append a new line with formatted statistics in CSV format
            writer.write(String.format("%s,%s,%d,%s%n",
                    username,
                    secretWord,
                    attempts,
                    win ? "win" : "loss"));
        }
    }
}
