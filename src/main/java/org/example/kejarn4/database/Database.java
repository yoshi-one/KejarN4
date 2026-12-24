package org.example.kejarn4.database;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/** Membuka database di folder pengguna dan menyiapkan tabelnya. */
public final class Database {

    private Database() {
    }

    public static Connection connect() throws SQLException {
        Path folder = Path.of(System.getProperty("user.home"), ".kejarn4");
        try {
            Files.createDirectories(folder);
        } catch (IOException e) {
            throw new SQLException("Folder data tidak bisa dibuat: " + folder, e);
        }

        Connection connection = DriverManager.getConnection(
                "jdbc:sqlite:" + folder.resolve("kejarn4.db"));

        try (Statement statement = connection.createStatement()) {
            statement.execute("CREATE TABLE IF NOT EXISTS quiz_result ("
                    + "lesson INTEGER PRIMARY KEY, best INTEGER NOT NULL)");
            statement.execute("CREATE TABLE IF NOT EXISTS used_question ("
                    + "lesson INTEGER NOT NULL, question_key TEXT NOT NULL, "
                    + "PRIMARY KEY (lesson, question_key))");
            statement.execute("CREATE TABLE IF NOT EXISTS known_card ("
                    + "lesson INTEGER NOT NULL, word TEXT NOT NULL, "
                    + "PRIMARY KEY (lesson, word))");
        }
        return connection;
    }
}