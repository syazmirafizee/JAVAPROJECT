// Creator: Member 3 | Tester: [name]
import java.io.*;
import java.nio.file.*;
import java.util.*;

/** Rewards, plus score storage in a text file (points,percent,name). */
public class ScoreManager implements Rewardable {
    private final Path file;
    public ScoreManager(String fileName) { file = Paths.get(fileName); }

    @Override public int getStars(int p) { return p >= 80 ? 3 : p >= 60 ? 2 : p >= 40 ? 1 : 0; }
    @Override public String getBadge(int p) {
        return p >= 80 ? "Java Master" : p >= 60 ? "Code Builder" : p >= 40 ? "Apprentice" : "Beginner";
    }
    @Override public String getBadge(int p, int seconds) {
        return p >= 80 && seconds < 120 ? "Speed Coder" : getBadge(p);
    }

    public void save(String name, int points, int percent) {
        if (name == null || name.trim().isEmpty()) name = "Player";
        String line = points + "," + percent + "," + name.trim() + System.lineSeparator();
        try {
            Files.write(file, line.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("Could not save score: " + e.getMessage());
        }
    }

    public List<String> top(int n) {
        List<String[]> rows = new ArrayList<>();
        try {
            for (String s : Files.readAllLines(file)) {
                String[] r = s.split(",", 3);
                if (r.length == 3) rows.add(r);
            }
        } catch (IOException e) {
            return Collections.singletonList("No scores yet.");
        }
        rows.sort((a, b) -> Integer.parseInt(b[0]) - Integer.parseInt(a[0]));
        List<String> out = new ArrayList<>();
        for (String[] r : rows.subList(0, Math.min(n, rows.size())))
            out.add((out.size() + 1) + ". " + r[2] + "  " + r[0] + " pts (" + r[1] + "%)");
        return out;
    }
}
