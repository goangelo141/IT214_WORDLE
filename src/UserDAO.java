package src;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.*;
import java.util.Objects;

public final class UserDAO {
    private final DatabaseManager databaseManager;

    public UserDAO(DatabaseManager databaseManager) {
        this.databaseManager = Objects.requireNonNull(databaseManager, "databaseManager");
    }

    public void createUser(String username, String passwordHash) throws SQLException {
        String sql = "INSERT INTO users (username, password_hash) VALUES (?, ?)";
        try (Connection connection = databaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, username);
            statement.setString(2, passwordHash);
            statement.executeUpdate();
        }
    }

    /**
     * Returns null if no user has the supplied username.
     */
    public User getUserByUsername(String username) throws SQLException {
        String sql = "SELECT id, username, password_hash, streak, games_played, wins "
            + "FROM users WHERE username = ?";
        try (Connection connection = databaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, username);
            try (ResultSet results = statement.executeQuery()) {
                if (!results.next()) {
                    return null;
                }
                return new User(
                    results.getInt("id"),
                    results.getString("username"),
                    results.getString("password_hash"),
                    results.getInt("streak"),
                    results.getInt("games_played"),
                    results.getInt("wins")
                );
            }
        }
    }

    public void updateStreak(int userId, int streak) throws SQLException {
        String sql = "UPDATE users SET streak = ? WHERE id = ?";
        try (Connection connection = databaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, streak);
            statement.setInt(2, userId);
            requireUpdatedUser(statement.executeUpdate(), userId);
        }
    }

    public void updateStats(int userId, int gamesPlayed, int wins) throws SQLException {
        String sql = "UPDATE users SET games_played = ?, wins = ? WHERE id = ?";
        try (Connection connection = databaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, gamesPlayed);
            statement.setInt(2, wins);
            statement.setInt(3, userId);
            requireUpdatedUser(statement.executeUpdate(), userId);
        }
    }

    // Returns true if a user with the supplied username exists, false otherwise.
    public boolean usernameExists(String username) throws SQLException {
        return getUserByUsername(username) != null;
}

    /**
     * Compares the supplied encoded hash with the stored hash.
     * Password hashing and salted-hash verification must be handled by the caller.
     */
    public boolean validateLogin(String username, String passwordHash) throws SQLException {
        String sql = "SELECT password_hash FROM users WHERE username = ?";
        try (Connection connection = databaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, username);
            try (ResultSet results = statement.executeQuery()) {
                if (!results.next()) {
                    return false;
                }
                byte[] storedHash = results.getString("password_hash").getBytes(StandardCharsets.UTF_8);
                byte[] suppliedHash = passwordHash.getBytes(StandardCharsets.UTF_8);
                return MessageDigest.isEqual(storedHash, suppliedHash);
            }
        }
    }

    private void requireUpdatedUser(int updatedRows, int userId) throws SQLException {
        if (updatedRows == 0) {
            throw new SQLException("No user found with id " + userId);
        }
    }
}
