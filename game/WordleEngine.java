package game;

import java.util.Scanner;

public class WordleEngine {
    // The secret word that the player needs to guess
    private final String secretWord;
    // Scanner object to read user input from the console
    private final Scanner scanner;

    // Constructor: initializes the secret word and sets up the scanner
    public WordleEngine(String secretWord) {
        this.secretWord = secretWord.toLowerCase(); // Convert the secret word to lowercase for consistency
        this.scanner = new Scanner(System.in); // Create a scanner to read input
    }

    // Main game loop
    public void play() {
        System.out.println("Welcome to the Wordle game! Guess the 5-letter word.");
        int attempts = 0; // Counter for the number of attempts

        // Player has up to 6 attempts to guess the word
        while (attempts < 6) {
            System.out.print("Enter your guess: ");
            String guess = scanner.nextLine().trim().toLowerCase(); // Read and normalize input

            // Validate that the guess is exactly 5 letters long
            if (guess.length() != 5) {
                System.out.println("Invalid guess! Please enter a 5-letter word.");
                continue; // Skip to the next iteration without counting this attempt
            }

            attempts++; // Increase attempt count

            // Placeholder for feedback logic (e.g., using FeedbackGenerator)
            System.out.println("Feedback: ..."); // Here you would call FeedbackGenerator.generate(secretWord, guess)

            // Check if the guess matches the secret word
            if (guess.equals(secretWord)) {
                System.out.println("Well done! You guessed the word in " + attempts + " attempts.");
                return; // End the game if the word is guessed correctly
            }

            // Show remaining attempts
            System.out.println("Remaining attempts: " + (6 - attempts));
        }

        // If all attempts are used, reveal the correct word
        System.out.println("You lost! The correct word was: " + secretWord);
    }
}
