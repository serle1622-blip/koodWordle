package game;

import java.util.Set;

public class FeedbackGenerator {

    private final String ANSI_GREEN;
    private final String ANSI_YELLOW;
    private final String ANSI_WHITE;
    private final String ANSI_RESET;

    public FeedbackGenerator() {
        this.ANSI_GREEN = "\u001B[32m";
        this.ANSI_YELLOW = "\u001B[33m";
        this.ANSI_WHITE = "\u001B[37m";
        this.ANSI_RESET = "\u001B[0m";
    }

    public String generateColoredFeedback(String secret, String guess) {
        char[] secretChars = secret.toCharArray();
        char[] guessChars = guess.toCharArray();

        String[] colors = new String[guessChars.length];
        boolean[] matchedSecret = new boolean[secretChars.length];

        // First pass: greens
        for (int i = 0; i < guessChars.length; i++) {
            if (guessChars[i] == secretChars[i]) {
                colors[i] = ANSI_GREEN;
                matchedSecret[i] = true;
            }
        }

        // Second pass: yellows / whites
        for (int i = 0; i < guessChars.length; i++) {
            if (colors[i] != null) {
                continue; // already green
            }
            char g = guessChars[i];
            boolean found = false;
            for (int j = 0; j < secretChars.length; j++) {
                if (!matchedSecret[j] && secretChars[j] == g) {
                    found = true;
                    matchedSecret[j] = true;
                    break;
                }
            }
            if (found) {
                colors[i] = ANSI_YELLOW;
            } else {
                colors[i] = ANSI_WHITE;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < guessChars.length; i++) {
            sb.append(colors[i]).append(Character.toUpperCase(guessChars[i])).append(ANSI_RESET);
        }
        return sb.toString();
    }

    public void updateUsedLetters(Set<Character> usedLetters, String guess, String secret) {
        for (char c : guess.toCharArray()) {
            char lower = Character.toLowerCase(c);
            if (secret.indexOf(lower) == -1) { // ainult tähed, mida secret’is pole
                usedLetters.add(lower);
            }
        }
    }

    public String getRemainingLetters(Set<Character> usedLetters) {
        StringBuilder sb = new StringBuilder();

        for (char c = 'A'; c <= 'Z'; c++) {
            char lower = Character.toLowerCase(c);
            if (!usedLetters.contains(lower)) { // ← JÄÄB SAMAKS
                sb.append(c).append(' ');
            }
        }

        return sb.toString().trim();
    }
}