package src;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public final class DatabaseManager {
    private static final String DATABASE_URL = "jdbc:sqlite:wordle.db";
    private static final String CREATE_USERS_TABLE =
        "CREATE TABLE IF NOT EXISTS users ("
            + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
            + "username TEXT UNIQUE NOT NULL, "
            + "password_hash TEXT NOT NULL, "
            + "streak INTEGER NOT NULL DEFAULT 0 CHECK (streak >= 0), "
            + "games_played INTEGER NOT NULL DEFAULT 0 CHECK (games_played >= 0), "
            + "wins INTEGER NOT NULL DEFAULT 0 CHECK (wins >= 0)"
            + ")";

    public DatabaseManager() throws SQLException {
        initializeDatabase();
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DATABASE_URL);
    }

    private void initializeDatabase() throws SQLException {
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(CREATE_USERS_TABLE)) {
            statement.execute();
        }
    }
}
