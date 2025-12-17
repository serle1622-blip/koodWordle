package io;

import java.io.*;
import model.UserGame;

public class StatsManager {

    private final String FILE_NAME = "stats.txt";

    public void appendGame(UserGame game) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(game.username() + "," + game.secretWord() + "," + game.attempts() + ","
                    + (game.win() ? "win" : "loss") + "\n");
        } catch (IOException e) {
            // ignore for tests
        }
    }

    public void showStats(String username) {
        int gamesPlayed = 0;
        int gamesWon = 0;
        int totalAttempts = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length != 4)
                    continue;

                String user = parts[0];
                int attempts = Integer.parseInt(parts[2]);
                boolean win = parts[3].equals("win");

                if (user.equals(username)) {
                    gamesPlayed++;
                    totalAttempts += attempts;
                    if (win)
                        gamesWon++;
                }
            }
        } catch (IOException e) {
            // ignore
        }

        System.out.println("Stats for " + username + ":");
        System.out.println("Games played: " + gamesPlayed);
        System.out.println("Games won: " + gamesWon);

        double avg = gamesPlayed == 0 ? 0.0 : (double) totalAttempts / gamesPlayed;
        System.out.println("Average attempts per game: " + avg);
    }
}