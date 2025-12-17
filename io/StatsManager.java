package io; // Märgib, et StatsWriter klass asub paketi `io` all.

import java.io.FileWriter;
import java.io.IOException;

public class StatsManager {
    private final String filePath;

    public StatsManager(String filePath) {
        this.filePath = filePath;
    }

    public void writeStat(String username, String secretWord, int attempts, boolean win) throws IOException {
        try (FileWriter writer = new FileWriter(filePath, true)) {
            writer.write(String.format("%s,%s,%d,%s%n", username, secretWord, attempts, win ? "win" : "loss"));
        }
    }
}