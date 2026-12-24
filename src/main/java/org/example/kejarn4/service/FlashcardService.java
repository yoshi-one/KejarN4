package org.example.kejarn4.service;

import org.example.kejarn4.database.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.Set;

/** Menyimpan kartu yang sudah dihafal. */
public class FlashcardService {

    public Set<String> getKnown(int lesson) {
        Set<String> words = new HashSet<>();
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(
                     "SELECT word FROM known_card WHERE lesson = ?")) {
            statement.setInt(1, lesson);
            try (ResultSet rows = statement.executeQuery()) {
                while (rows.next()) {
                    words.add(rows.getString("word"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal membaca hafalan: " + e.getMessage());
        }
        return words;
    }

    public void markKnown(int lesson, String word) {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(
                     "INSERT OR IGNORE INTO known_card (lesson, word) VALUES (?, ?)")) {
            statement.setInt(1, lesson);
            statement.setString(2, word);
            statement.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Gagal menyimpan hafalan: " + e.getMessage());
        }
    }

    public void reset(int lesson) {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(
                     "DELETE FROM known_card WHERE lesson = ?")) {
            statement.setInt(1, lesson);
            statement.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Gagal mereset hafalan: " + e.getMessage());
        }
    }
}