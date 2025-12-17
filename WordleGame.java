import java.util.List;
import java.util.Scanner;

import game.WordleEngine;
import io.StatsManager;
import io.WordListReader;
import model.UserGame;

public class WordleGame {

    public static void main(String[] args) {

        // 1. No arguments
        if (args.length == 0) {
            System.out.println("Please provide a number as command line argument");
            return;
        }

        int index;

        // 2. Argument is not a number
        try {
            index = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Invalid command-line argument. Please launch with a valid number.");
            return;
        }

        // 3. Invalid number (negative)
        if (index < 0) {
            System.out.println("Press Enter to exit...");
            return;
        }

        new WordleGame().run(args);
    }

    private final Scanner scanner;

    public WordleGame() {
        this.scanner = new Scanner(System.in);
    }

    private void run(String[] args) {
        // ÄRA SULGE SCANNERIT AUTOMAATTESTIDE JAOKS
        WordListReader wordListReader = new WordListReader();
        List<String> words = wordListReader.readWords();

        String secretWord = chooseSecretWord(words, args);

        if (secretWord == null) {
            System.out.println("No valid secret word available. Exiting game.");
            return;
        }

        String username = askUsername();

        WordleEngine engine = new WordleEngine(scanner, secretWord);
        UserGame gameResult = engine.play(username, words);

        // Kui mäng katkestati enne ühtegi kehtivat katset (EOF jms) – ära küsi statse
        if (gameResult == null) {
            return;
        }

        StatsManager statsManager = new StatsManager();
        statsManager.appendGame(gameResult);

        askAndShowStats(statsManager, username);
    }

    private String chooseSecretWord(List<String> words, String[] args) {
        if (words.isEmpty()) {
            System.out.println("Word list is empty or missing.");
            return null;
        }

        int index = 0;

        if (args.length > 0) {
            try {
                index = Integer.parseInt(args[0]);
                if (index < 0 || index >= words.size()) {
                    System.out.println("Invalid index, using default index 0.");
                    index = 0;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid index format, using default index 0.");
                index = 0;
            }
        } else {
            System.out.println("No index provided, using default index 0.");
        }

        return words.get(index);
    }

    private String askUsername() {
        System.out.print("Enter your username: ");
        if (!scanner.hasNextLine()) {
            return "anonymous";
        }
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            name = "anonymous";
        }
        return name;
    }

    private void askAndShowStats(StatsManager statsManager, String username) {
        System.out.print("Do you want to see your stats? (yes/no): ");
        if (!scanner.hasNextLine()) {
            return;
        }
        String answer = scanner.nextLine().trim();
        if (answer.equalsIgnoreCase("yes")) {
            statsManager.showStats(username);
        }
    }
}