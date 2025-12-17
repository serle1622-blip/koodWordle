package io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class WordListReader {

    private final String wordListFileName;

    public WordListReader() {
        this.wordListFileName = "wordle-words.txt";
    }

    public List<String> readWords() {
        List<String> words = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(wordListFileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String word = line.trim().toLowerCase();
                if (word.length() == 5 && word.matches("[a-zA-Z]+")) {
                    words.add(word);
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read word list file: " + wordListFileName);
        }
        return words;
    }
}