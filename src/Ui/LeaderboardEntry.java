package Ui;

public class LeaderboardEntry implements Comparable<LeaderboardEntry> {
    private String name;
    private int score;

    public LeaderboardEntry(String name, int score) {
        this.name = name;
        this.score = score;
    }
    public String getName() { return name; }
    public int getScore() { return score; }
    @Override
    public int compareTo(LeaderboardEntry other) {
        return Integer.compare(other.score, this.score); // גבוה → נמוך
    }
    @Override
    public String toString() {
        return name + "," + score;
    }
    public static LeaderboardEntry fromString(String line) {
        String[] parts = line.split(",");
        return new LeaderboardEntry(parts[0], Integer.parseInt(parts[1]));
    }
}