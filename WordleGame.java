import game.WordleEngine;
import game.FeedbackGenerator;
import io.WordListReader;
import io.StatsListReader; // Kui seda kasutatakse hiljem

public class WordleGame {
    public static void main(String[] args) {
        WordListReader wordList;
        try {
            wordList = new WordListReader("wordle-words.txt");
        } catch (Exception e) {
            System.out.println("Faili lugemine ebaõnnestus: " + e.getMessage());
            return;
        }

        // Kontrolli argumentide
        if (args.length != 1) {
            System.out.println("Kasutus: java WordleGame <wordIndex>");
            return;
        }

        int wordIndex;
        try {
            wordIndex = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Ebavaõnnestunud argumendi tõlgendamine.");
            return;
        }

        String secretWord;
        try {
            secretWord = wordList.getWord(wordIndex);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Ei leia sõna määratud indeksist.");
            return;
        }

        WordleEngine game = new WordleEngine(secretWord);
        game.play();
    }
}