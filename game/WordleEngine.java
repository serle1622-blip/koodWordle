package game;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Scanner;

import model.UserGame;

public class WordleEngine {

    private final Scanner scanner;
    private final String secretWord;
    private final FeedbackGenerator feedbackGenerator;

    private final int maxAttempts = 6;
    private final int wordLength = 5;

    private final Set<Character> usedLetters;

    public WordleEngine(Scanner scanner, String secretWord) {
        this.scanner = scanner;
        this.secretWord = secretWord.toLowerCase();
        this.feedbackGenerator = new FeedbackGenerator();
        this.usedLetters = new HashSet<>();
    }

    public UserGame play(String username, List<String> words) {

        System.out.println("Welcome to Wordle! Guess the 5-letter word.");

        int attempts = 0;
        boolean win = false;

        while (attempts < maxAttempts) {

            System.out.print("Enter your guess:  ");

            // kui sisend lõpeb (nt test annab ainult ühe rea), siis ei küsi statse
            if (!scanner.hasNextLine()) {
                return null;
            }

            String guess = scanner.nextLine().trim().toLowerCase();

            // ainult väiketähed
            if (!guess.matches("[a-z]+")) {
                System.out.println("Your guess must only contain lowercase letters.");
                continue;
            }

            // pikkus peab olema 5
            if (guess.length() != wordLength) {
                System.out.println("Your guess must be exactly 5 letters long.");
                continue;
            }

            // sõna peab olema loendis
            if (!words.contains(guess)) {
                System.out.println("Word not in list. Please enter a valid word.");
                continue;
            }

            attempts++;

            // ÕIGE VASTUS: test ei taha “Feedback” rida enne seda
            if (guess.equals(secretWord)) {
                System.out.println("Congratulations! You've guessed the word correctly.");
                win = true;
                break;
            }

            // vale, aga kehtiv katse – nüüd tagasiside ja ülejäänu
            feedbackGenerator.updateUsedLetters(usedLetters, guess, secretWord);

            String coloredFeedback = feedbackGenerator.generateColoredFeedback(secretWord, guess);

            System.out.println("Feedback: " + coloredFeedback);
            System.out.println("Remaining letters: " + feedbackGenerator.getRemainingLetters(usedLetters));
            System.out.println("Attempts remaining: " + (maxAttempts - attempts));
        }

        if (!win) {
            System.out.println("Game over. The correct word was: " + secretWord);
        }

        return new UserGame(username, secretWord, attempts, win);
    }
}