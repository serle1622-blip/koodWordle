import java.io.*;

public class Stats {
    public void save(String user, String word, int attempts, boolean win) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("stats.csv", true))) {
            bw.write(user + "," + word + "," + attempts + "," + (win ? "win" : "loss"));
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Could not write stats.");
        }
    }
}
