package game;

import java.util.Scanner;

public class WordleEngine {
    private final String secretWord;
    private final Scanner scanner;

    public WordleEngine(String secretWord) {
        this.secretWord = secretWord.toLowerCase();
        this.scanner = new Scanner(System.in);
    }

    public void play() {
        System.out.println("Tere tulemast Wordle mängu! Arva 5-täheline sõna.");
        int attempts = 0;

        while (attempts < 6) {
            System.out.print("Sisesta oma pakkumine: ");
            String guess = scanner.nextLine().trim().toLowerCase();

            if (guess.length() != 5) {
                System.out.println("Pakkumine ei ole korrektne! Sisesta 5-täheline sõna.");
                continue;
            }

            attempts++;
            System.out.println("Tagasiside: ..."); // Siia tagasiside loogika
            if (guess.equals(secretWord)) {
                System.out.println("Tubli! Arvasid sõna ära " + attempts + " katsega.");
                return;
            }

            System.out.println("Järelejäänud katsed: " + (6 - attempts));
        }

        System.out.println("Kaotasid! Õige sõna oli: " + secretWord);
    }
}