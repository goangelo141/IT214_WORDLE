package src;

public final class User {
    private final int id;
    private final String username;
    private final String passwordHash;
    private final int streak;
    private final int gamesPlayed;
    private final int wins;

    public User(int id, String username, String passwordHash, int streak, int gamesPlayed, int wins) {
        this.id = id;
        this.username = username;
        this.passwordHash = passwordHash;
        this.streak = streak;
        this.gamesPlayed = gamesPlayed;
        this.wins = wins;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public int getStreak() {
        return streak;
    }

    public int getGamesPlayed() {
        return gamesPlayed;
    }

    public int getWins() {
        return wins;
    }

    @Override
    public String toString() {
        return "User{id=" + id
            + ", username='" + username + '\''
            + ", streak=" + streak
            + ", gamesPlayed=" + gamesPlayed
            + ", wins=" + wins
            + '}';
    }
}
