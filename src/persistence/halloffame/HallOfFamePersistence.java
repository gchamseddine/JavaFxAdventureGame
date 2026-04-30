package persistence.halloffame;

import oldgame.domain.character.combatants.heroes.Heroes;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public final class HallOfFamePersistence {

    private static final String FILE = "hall_of_fame.txt";

    private HallOfFamePersistence() {}

    public static void record(Heroes hero) {
        if (hero == null) return;

        int score = calculateScore(hero);

        String date = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        );

        String line = hero.getName() + "|" + score + "|" + date;

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE, true))) {
            writer.write(line);
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Error writing Hall of Fame: " + e.getMessage());
        }
    }

    public static List<HallEntry> load() {
        List<HallEntry> list = new ArrayList<>();

        File file = new File(FILE);
        if (!file.exists()) return list;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length != 3) continue;

                String name = parts[0];
                int score = Integer.parseInt(parts[1]);
                String date = parts[2];

                list.add(new HallEntry(name, score, date));
            }

        } catch (IOException e) {
            System.err.println("Error reading Hall of Fame: " + e.getMessage());
        }

        // sort descending
        list.sort((a, b) -> Integer.compare(b.score, a.score));

        return list;
    }

    public static int calculateScore(Heroes hero) {
        if (hero == null) return 0;
        return hero.getLevel() * 1000
                + hero.getXP()
                + hero.getCurrentHealth() * 5
                + hero.getTotalAttack() * 10
                + hero.getTotalDefense() * 10;
    }
}