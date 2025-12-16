public class Feedback {
    private String secret;
    private String guess;
    private boolean win;

    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String WHITE = "\u001B[37m";
    private static final String RESET = "\u001B[0m";

    public Feedback(String secret, String guess) {
        this.secret = secret;
        this.guess = guess;
        this.win = secret.equals(guess);
    }

    public void print() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < guess.length(); i++) {
            char g = guess.charAt(i);
            if (secret.charAt(i) == g) {
                sb.append(GREEN).append(Character.toUpperCase(g)).append(RESET).append(" ");
            } else if (secret.contains(String.valueOf(g))) {
                sb.append(YELLOW).append(Character.toUpperCase(g)).append(RESET).append(" ");
            } else {
                sb.append(WHITE).append(Character.toUpperCase(g)).append(RESET).append(" ");
            }
        }
        System.out.println(sb.toString().trim());
    }

    public boolean isWin() {
        return win;
    }
}
