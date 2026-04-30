package persistence.halloffame;

public class HallEntry {
    public final String name;
    public final int score;
    public final String date;

    public HallEntry(String name, int score, String date) {
        this.name = name;
        this.score = score;
        this.date = date;
    }
}