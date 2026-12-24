package org.example.kejarn4.service;

import org.example.kejarn4.database.Database;
import org.example.kejarn4.model.QuizItem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Menyimpan progres ke SQLite, dengan salinan di memori. */
public final class ProgressService {
    public static final int PASS_SCORE = 70;
    public static final int ROUND_SIZE = 15;

    private static final Map<Integer, Integer> BEST = new HashMap<>();
    private static final Map<Integer, Set<String>> USED = new HashMap<>();

    static {
        load();
    }

    private ProgressService() {
    }

    /** Mengambil soal yang belum muncul. Diulang dari awal jika semua sudah muncul. */
    public static List<QuizItem> nextRound(int lesson, List<QuizItem> bank) {
        Set<String> used = USED.computeIfAbsent(lesson, key -> new HashSet<>());
        List<QuizItem> remaining = new ArrayList<>(bank);
        remaining.removeIf(item -> used.contains(keyOf(item)));

        if (remaining.isEmpty()) {
            remaining.addAll(bank);
            used.clear();
            deleteUsed(lesson);
        }
        Collections.shuffle(remaining);

        List<QuizItem> round = new ArrayList<>(
                remaining.subList(0, Math.min(ROUND_SIZE, remaining.size())));
        round.forEach(item -> used.add(keyOf(item)));
        saveUsed(lesson, round);
        return round;
    }

    public static void save(int lesson, int percent) {
        BEST.merge(lesson, percent, Math::max);
        String sql = "INSERT OR REPLACE INTO quiz_result (lesson, best) VALUES (?, ?)";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, lesson);
            statement.setInt(2, BEST.get(lesson));
            statement.executeUpdate();
        } catch (SQLException e) {
            report("menyimpan skor", e);
        }
    }

    public static int getBest(int lesson) {
        return BEST.getOrDefault(lesson, 0);
    }

    public static String getStatus(int lesson) {
        if (!BEST.containsKey(lesson)) {
            return "Belum dikerjakan";
        }
        String result = getBest(lesson) >= PASS_SCORE ? "Lulus" : "Belum lulus";
        return "✓ Selesai · " + result + " · Skor terbaik " + getBest(lesson) + "%";
    }

    private static String keyOf(QuizItem item) {
        return item.prompt() + "|" + item.japanese() + "|" + item.correct();
    }

    private static void load() {
        try (Connection connection = Database.connect()) {
            try (PreparedStatement statement =
                         connection.prepareStatement("SELECT lesson, best FROM quiz_result");
                 ResultSet rows = statement.executeQuery()) {
                while (rows.next()) {
                    BEST.put(rows.getInt("lesson"), rows.getInt("best"));
                }
            }
            try (PreparedStatement statement = connection.prepareStatement(
                    "SELECT lesson, question_key FROM used_question");
                 ResultSet rows = statement.executeQuery()) {
                while (rows.next()) {
                    USED.computeIfAbsent(rows.getInt("lesson"), key -> new HashSet<>())
                            .add(rows.getString("question_key"));
                }
            }
        } catch (SQLException e) {
            report("membaca progres", e);
        }
    }

    private static void saveUsed(int lesson, List<QuizItem> items) {
        String sql = "INSERT OR IGNORE INTO used_question (lesson, question_key) VALUES (?, ?)";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            for (QuizItem item : items) {
                statement.setInt(1, lesson);
                statement.setString(2, keyOf(item));
                statement.addBatch();
            }
            statement.executeBatch();
        } catch (SQLException e) {
            report("menyimpan daftar soal", e);
        }
    }

    private static void deleteUsed(int lesson) {
        try (Connection connection = Database.connect();
             PreparedStatement statement =
                     connection.prepareStatement("DELETE FROM used_question WHERE lesson = ?")) {
            statement.setInt(1, lesson);
            statement.executeUpdate();
        } catch (SQLException e) {
            report("mengulang daftar soal", e);
        }
    }

    private static void report(String action, SQLException e) {
        System.err.println("Gagal " + action + ": " + e.getMessage());
    }
}