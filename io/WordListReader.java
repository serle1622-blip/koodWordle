package io; // Indicates that the WordListReader class belongs to the `io` package.

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class WordListReader {
    // A list that stores all words read from the file
    private final List<String> words;

    /**
     * Constructor: reads words from the given file path and stores them in a list.
     * Each line in the file is treated as a separate word.
     *
     * @param filePath path to the file containing words
     * @throws IOException if the file cannot be read
     */
    public WordListReader(String filePath) throws IOException {
        words = new ArrayList<>();
        // Use try-with-resources to ensure BufferedReader is closed automatically
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            // Read each line until the end of the file
            while ((line = br.readLine()) != null) {
                words.add(line.trim()); // Trim whitespace and add the word to the list
            }
        }
    }

    /**
     * Returns the word at the specified index.
     *
     * @param index position of the word in the list
     * @return the word at the given index
     * @throws IndexOutOfBoundsException if the index is invalid
     */
    public String getWord(int index) {
        if (index < 0 || index >= words.size()) {
            throw new IndexOutOfBoundsException("Word index out of bounds.");
        }
        return words.get(index);
    }
}
