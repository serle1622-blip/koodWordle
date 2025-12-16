import java.util.Scanner;

public class Game {
    private Scanner scanner = new Scanner(System.in);
    private WordList wordList = new WordList();
    private Stats stats = new Stats();

    public void start(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java WordleGame <index>");
            return;
        }

        int index;
        try {
            index = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Usage: java WordleGame <index>");
            return;
        }

        String secret = wordList.getWord(index);
        if (secret == null) {
            System.out.println("Invalid index.");
            return;
        }

        System.out.println("Welcome to Wordle!");
        System.out.println("Guess the 5-letter word!");

        int attempts = 0;
        boolean win = false;

        while (attempts < 6 && !win) {
            System.out.print("Enter guess: ");
            if (!scanner.hasNextLine())
                break;
            String guess = scanner.nextLine().trim().toLowerCase();

            if (guess.length() != 5) {
                System.out.println("Invalid guess. Must be 5 letters.");
                continue;
            }

            attempts++;
            Feedback feedback = new Feedback(secret, guess);
            feedback.print();

            if (feedback.isWin()) {
                win = true;
                System.out.println("You won in " + attempts + " attempts!");
            } else {
                System.out.println("Attempts left: " + (6 - attempts));
            }
        }

        if (!win) {
            System.out.println("You lost. The word was: " + secret);
        }

        stats.save(System.getProperty("user.name"), secret, attempts, win);
    }
}
