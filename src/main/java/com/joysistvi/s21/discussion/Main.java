package com.joysistvi.s21.discussion;

import org.mindrot.jbcrypt.BCrypt;

import java.sql.*;

public class Main {

    static String url = "jdbc:mysql://localhost:3306/studio_db";
    static String username = "root";
    static String password = "";

    public static void main(String[] args) {
        createUser("user", "user123", "user@gmail.com");
    }

    // Ducking Exception
    static Connection connect() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }


    // [SECTION] User's CRUD Operation

    static void createUser(String username, String rawPassword, String email) {
        String query = "INSERT INTO users (username, password, email) VALUES (?, ?, ?)";

        // GUARD CLAUSE / VALIDATION / EARLY EXIT
        if (username == null || username.trim().isEmpty()) {
            System.out.println("\nValidation Error: Username is required.");
            return;
        }

        if (email == null || email.trim().isEmpty() || !email.contains("@")) {
            System.out.println("\nValidation Error: Valid email is required.");
            return;
        }

        if (rawPassword == null || rawPassword.trim().length() < 6) {
            System.out.println("\nValidation Error: Password must be at least 6 characters.");
            return;
        }

        // BCRYPT HASHING: Never store plain-text passwords in the database.
        // BCrypt.gensalt() generates a random salt per password, so hashing the same password
        // twice produces two different hashes—both remain verifiable via BCrypt.checkpw().
        String hashedPassword = BCrypt.hashpw(rawPassword.trim(), BCrypt.gensalt());

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query);
        ) {
            prep.setString(1, username.trim());
            prep.setString(2, hashedPassword);
            prep.setString(3, email.trim());

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nUser '" + username.trim() + "' created successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Create User Error: " + e.getMessage());
        }
    }

    // ==========================================
// LOGIN USER (WITHOUT RETRIEVING ID + BCRYPT VERIFY)
// ==========================================
// Teaching Note: Here we only verify credentials and greet the user by username/role—
// no need to fetch or return the user ID at this stage.
    public static void loginUser(String uname, String candidatePassword) {
        // GUARD CLAUSE 1: Early exit if username is blank/null.
        if (uname == null || uname.trim().isEmpty()) {
            System.out.println("\nValidation Error: Username is required to log in.");
            return;
        }

        // GUARD CLAUSE 2: Early exit if password is missing/empty.
        if (candidatePassword == null || candidatePassword.isEmpty()) {
            System.out.println("\nValidation Error: Password is required to log in.");
            return;
        }

        // Look up the user by username first so we can retrieve the stored BCrypt hash.
        // Notice we do NOT select or read 'id' here.
        String query = "SELECT username, password, role FROM users WHERE username = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, uname.trim());

            try (ResultSet res = prep.executeQuery()) {
                if (res.next()) {
                    String storedHash = res.getString("password");

                    // BCrypt.checkpw(plainText, storedHash) safely compares the entered password
                    // against the stored hash (extracting the salt automatically).
                    // Note: If a seeded DB row has a plain-text password instead of a BCrypt hash,
                    // BCrypt.checkpw() will return false / throw an error unless hashed first.
                    if (BCrypt.checkpw(candidatePassword, storedHash)) {
                        String username = res.getString("username");
                        String role = res.getString("role");
                        System.out.println("\nLogin successful! Welcome, " + username + " (Role: " + role + ")");
                    } else {
                        // Generic message: avoids telling attackers whether the username exists or not.
                        System.out.println("\nLogin failed: Invalid username or password.");
                    }
                } else {
                    // Same generic message when username is not found.
                    System.out.println("\nLogin failed: Invalid username or password.");
                }
            }
        } catch (SQLException e) {
            System.out.println("\nLogin Error: " + e.getMessage());
        }
    }
}