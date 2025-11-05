package main;
import java.sql.*;
public class PlayerDatabase {
   public static void registerPlayer(String username) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            // Check if player exists
            String checkQuery = "SELECT * FROM players WHERE username = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();

            if (!rs.next()) {
                // Create new player
                String insertQuery = "INSERT INTO players (username) VALUES (?)";
                PreparedStatement insertStmt = conn.prepareStatement(insertQuery);
                insertStmt.setString(1, username);
                insertStmt.executeUpdate();
                System.out.println("🆕 New player created: " + username);
            } else {
                System.out.println("👋 Welcome back, " + username + "!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Update wins or losses
    public static void updateStats(String username, boolean won) {
        String query = won ?
            "UPDATE players SET wins = wins + 1 WHERE username = ?" :
            "UPDATE players SET losses = losses + 1 WHERE username = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, username);
            stmt.executeUpdate();
            System.out.println("✅ Stats updated for " + username);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    } 
}
