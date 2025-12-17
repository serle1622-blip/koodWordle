package game; // Märgib, et Feedback klass asub samas paketis mis Game.

public class FeedbackGenerator {
    public static String generate(String secretWord, String guess) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            if (guess.charAt(i) == secretWord.charAt(i)) {
                result.append("\u001B[32m").append(guess.charAt(i)).append("\u001B[0m"); // Green for correct position
            } else if (secretWord.contains(guess.substring(i, i + 1))) {
                result.append("\u001B[33m").append(guess.charAt(i)).append("\u001B[0m"); // Yellow for wrong position
            } else {
                result.append("\u001B[37m").append(guess.charAt(i)).append("\u001B[0m"); // White for incorrect letter
            }
        }
        return result.toString();
    }
}