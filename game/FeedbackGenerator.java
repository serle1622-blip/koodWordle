package game; // Indicates that the FeedbackGenerator class belongs to the same package as Game.

public class FeedbackGenerator {

    // This method generates feedback for a guessed word compared to the secret
    // word.
    // It highlights letters in different colors depending on correctness:
    // Green = correct letter in the correct position
    // Yellow = correct letter but in the wrong position
    // White = incorrect letter
    public static String generate(String secretWord, String guess) {
        StringBuilder result = new StringBuilder();

        // Loop through each character of the guess (assuming word length is 5)
        for (int i = 0; i < 5; i++) {
            // Case 1: Letter is in the correct position
            if (guess.charAt(i) == secretWord.charAt(i)) {
                result.append("\u001B[32m") // ANSI escape code for green text
                        .append(guess.charAt(i))
                        .append("\u001B[0m"); // Reset color
            }
            // Case 2: Letter exists in the secret word but in a different position
            else if (secretWord.contains(guess.substring(i, i + 1))) {
                result.append("\u001B[33m") // ANSI escape code for yellow text
                        .append(guess.charAt(i))
                        .append("\u001B[0m"); // Reset color
            }
            // Case 3: Letter does not exist in the secret word
            else {
                result.append("\u001B[37m") // ANSI escape code for white text
                        .append(guess.charAt(i))
                        .append("\u001B[0m"); // Reset color
            }
        }

        // Return the formatted string with colored feedback
        return result.toString();
    }
}
