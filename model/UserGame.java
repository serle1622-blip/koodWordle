package model;

public record UserGame(String username, String secretWord, int attempts, boolean win) {

    public UserGame(String username, String secretWord, int attempts, boolean win) {
        this.username = username;
        this.secretWord = secretWord;
        this.attempts = attempts;
        this.win = win;
    }

    public String getUsername() {
        return username;
    }

    public String getSecretWord() {
        return secretWord;
    }

    public int getAttempts() {
        return attempts;
    }

    public boolean isWin() {
        return win;
    }
}