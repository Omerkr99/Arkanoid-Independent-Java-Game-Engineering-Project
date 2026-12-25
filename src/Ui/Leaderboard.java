package Ui;

import java.io.*;
import java.util.*;

public class Leaderboard {
    private static final int MAX_ENTRIES = 10;
    private List<LeaderboardEntry> entries = new ArrayList<>();
    private File file;

    public Leaderboard(String filename) {
        this.file = new File(filename);
        load();
    }

    // טעינה מהקובץ
    private void load() {
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                entries.add(LeaderboardEntry.fromString(line));
            }
            Collections.sort(entries);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // שמירה לקובץ
    private void save() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            for (LeaderboardEntry e : entries) {
                pw.println(e);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // הוספת תוצאה חדשה
    public void addScore(String name, int score) {
        entries.add(new LeaderboardEntry(name, score));
        Collections.sort(entries);

        if (entries.size() > MAX_ENTRIES) {
            entries = entries.subList(0, MAX_ENTRIES);
        }
        save();
    }

    public List<LeaderboardEntry> getEntries() {
        return Collections.unmodifiableList(entries);
    }
}
