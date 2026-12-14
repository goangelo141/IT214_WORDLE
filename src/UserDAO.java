package src;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.*;
import java.util.Objects;

public final class UserDAO {
    private final DatabaseManager databaseManager;

    public UserDAO(DatabaseManager databaseManager) {
        this.databaseManager = Objects.requireNonNull(databaseManager, "databaseManager");
    }

    public void createUser(String username, String password) throws SQLException {
        String normalizedUsername = username == null ? "" : username.trim();
        if (normalizedUsername.isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }
        if (getUserByUsername(normalizedUsername) != null) {
            throw new SQLException("Username already exists");
        }

        String sql = "INSERT INTO users (username, password_hash) VALUES (?, ?)";
        try (Connection connection = databaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, normalizedUsername);
            statement.setString(2, hashPassword(password));
            statement.executeUpdate();
        } catch (SQLException exception) {
            if (usernameExists(normalizedUsername)) {
                throw new SQLException("Username already exists", exception);
            }
            throw exception;
        }
    }

    public boolean usernameExists(String username) throws SQLException {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        return getUserByUsername(username.trim()) != null;
    }

    private static String hashPassword(String password) throws SQLException {
        try {
            byte[] hash = MessageDigest.getInstance("SHA-256")
                .digest(password.getBytes(StandardCharsets.UTF_8));
            char[] hexDigits = "0123456789abcdef".toCharArray();
            char[] encodedHash = new char[hash.length * 2];
            for (int index = 0; index < hash.length; index++) {
                int value = hash[index] & 0xff;
                encodedHash[index * 2] = hexDigits[value >>> 4];
                encodedHash[index * 2 + 1] = hexDigits[value & 0x0f];
            }
            return new String(encodedHash);
        } catch (NoSuchAlgorithmException exception) {
            throw new SQLException("Could not hash the password", exception);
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

    public boolean updatePasswordHash(String username, int currentStreak, String passwordHash)
        throws SQLException {
        String sql = "UPDATE users SET password_hash = ? WHERE username = ? AND streak = ?";
        try (Connection connection = databaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, passwordHash);
            statement.setString(2, username);
            statement.setInt(3, currentStreak);
            return statement.executeUpdate() > 0;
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

    public void updateGameStats(int userId, int gamesPlayed, int wins, int streak) throws SQLException {
        String sql = "UPDATE users SET games_played = ?, wins = ?, streak = ? WHERE id = ?";
        try (Connection connection = databaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, gamesPlayed);
            statement.setInt(2, wins);
            statement.setInt(3, streak);
            statement.setInt(4, userId);
            requireUpdatedUser(statement.executeUpdate(), userId);
        }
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
