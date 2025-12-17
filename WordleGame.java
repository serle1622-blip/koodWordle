import game.WordleEngine;
import game.FeedbackGenerator;
import io.WordListReader;
import io.StatsManager; // If this will be used later

public class WordleGame {
    public static void main(String[] args) {
        WordListReader wordList;
        try {
            // Try to load the word list from file
            wordList = new WordListReader("wordle-words.txt");
        } catch (Exception e) {
            System.out.println("Failed to read file: " + e.getMessage());
            return; // Exit if file cannot be read
        }

        // Check program arguments
        if (args.length != 1) {
            System.out.println("Usage: java WordleGame <wordIndex>");
            return; // Exit if argument count is incorrect
        }

        int wordIndex;
        try {
            // Try to parse the argument as an integer
            wordIndex = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Failed to interpret argument as a number.");
            return; // Exit if argument is not a valid integer
        }

        String secretWord;
        try {
            // Retrieve the word at the given index from the word list
            secretWord = wordList.getWord(wordIndex);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("No word found at the specified index.");
            return; // Exit if index is invalid
        }

        // Create a new WordleEngine with the chosen secret word
        WordleEngine game = new WordleEngine(secretWord);

        // Start the game loop
        game.play();
    }
}
