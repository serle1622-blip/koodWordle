package io; // Märgib, et WordList klass asub paketi `io` all.

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class WordListReader {
    private final List<String> words;

    public WordListReader(String filePath) throws IOException {
        words = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                words.add(line.trim());
            }
        }
    }

    public String getWord(int index) {
        if (index < 0 || index >= words.size()) {
            throw new IndexOutOfBoundsException("Word index out of bounds.");
        }
        return words.get(index);
    }
}