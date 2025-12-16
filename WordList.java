import java.io.*;
import java.util.*;

public class WordList {
    private List<String> words = new ArrayList<>();

    public WordList() {
        try (BufferedReader br = new BufferedReader(new FileReader("wordle-words.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                words.add(line.trim().toLowerCase());
            }
        } catch (IOException e) {
            System.out.println("Word list file missing.");
        }
    }

    public String getWord(int index) {
        if (index < 0 || index >= words.size())
            return null;
        return words.get(index);
    }
}
