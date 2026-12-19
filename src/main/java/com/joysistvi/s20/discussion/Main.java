package com.joysistvi.s20.discussion;

import java.sql.*;
import java.util.Scanner;

public class Main {

    static String url = "jdbc:mysql://localhost:3306/studio_db";
    static String username = "root";
    static String password = "";

    public static void main(String[] args) {

        viewAllAlbums();
    }

    // Ducking Exception
    static Connection connect() throws SQLException{
        return DriverManager.getConnection(url, username, password);

    }

    static void viewAllArtists() {
        String query = "SELECT * FROM artists WHERE is_active = false";

        // Try-with resources automatically closes Connection, Statement and ResultSet
        try (Connection conn = connect();
             Statement stmnt = conn.createStatement(); // Create Statement object to send SQL statement
             ResultSet res = stmnt.executeQuery(query); // Execute query and store the returned rows to resultset
        ) {
            System.out.println("\n----- Artists -----"); // Table Header
            System.out.printf("%-4s %-20s%n", "ID", "Name");

            //  res.next() moves the cursor row-by-row; return false when no more rows remain
            while (res.next()) {
                int id = res.getInt("id");
                String name = res.getString("name");

                // Print each row aligned with the header widths above.
                System.out.printf("%-4d %-20s%n", id, name);
            }
        } catch (SQLException e) {
            System.out.println("Read Artists: " + e.getMessage());
        }
    }

    static void viewAllArchivedArtists() {
        String query = "SELECT * FROM artists WHERE is_archived = 1";

        // Try-with resources automatically closes Connection, Statement and ResultSet
        try (Connection conn = connect();
             Statement stmnt = conn.createStatement(); // Create Statement object to send SQL statement
             ResultSet res = stmnt.executeQuery(query); // Execute query and store the returned rows to resultset
        ) {
            System.out.println("\n----- Artists -----"); // Table Header
            System.out.printf("%-4s %-20s%n", "ID", "Name");

            //  res.next() moves the cursor row-by-row; return false when no more rows remain
            while (res.next()) {
                int id = res.getInt("id");
                String name = res.getString("name");

                // Print each row aligned with the header widths above.
                System.out.printf("%-4d %-20s%n", id, name);
            }
        } catch (SQLException e) {
            System.out.println("Read Artists: " + e.getMessage());
        }
    }

    static void createArtist(String name) {
        String query = "INSERT INTO artists (name) VALUES (?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query);
        ) {
            prep.setString(1, name);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist " + name + " added successfully!\n");
                // RAW (Read After Write)
                viewAllArtists();
            } else {
                System.out.println("\nNo artists was inserted.");
            }
        } catch (Exception e) {
            System.out.println("Create Artist Error: " + e.getMessage());
        }
    }

    // Updates the name of an artist based on the supplied ID.
    static void updateArtist(int artistId, String newArtistName) {

        String query = "UPDATE artists SET name = ? WHERE id = ?";

        try (Connection connection = connect();
             PreparedStatement prep = connection.prepareStatement(query)) {

            prep.setString(1, newArtistName);
            prep.setInt(2, artistId);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist updated successfully!");
                viewAllArtists();
            } else {
                System.out.println("\nNo artist was updated. Check the artist ID.");
            }

        } catch (SQLException e) {
            System.out.println("Update Artist Error: " + e.getMessage());
        }
    }

    // Hard Delete / Permanent Delete
    static void deleteArtist(int artistId) {

        String query = "DELETE FROM artists WHERE id = ?";

        try (Connection connection = connect();
             PreparedStatement prep = connection.prepareStatement(query)) {

            prep.setInt(1, artistId);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist deleted permanently.");
                viewAllArtists();
            } else {
                System.out.println("\nNo artist was deleted. Check the artist ID.");
            }

        } catch (SQLException e) {
            System.out.println("Delete Artist Error: " + e.getMessage());
        }
    }

    // Soft Delete / Archive
    static void archiveArtist(int artistId) {
        String query = "UPDATE artists SET is_archived = 1 WHERE id = ?";

        try (Connection connection = connect();
             PreparedStatement prep = connection.prepareStatement(query)) {

            prep.setInt(1, artistId);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist archived successfully.");
                viewAllArtists();
            } else {
                System.out.println("\nNo artist was archived. Check the artist ID.");
            }

        } catch (SQLException e) {
            System.out.println("Archive Artist Error: " + e.getMessage());
        }
    }

    static void restoreArtist(int artistId) {
        String query = "UPDATE artists SET is_archived = 0 WHERE id = ?";

        try (Connection connection = connect();
             PreparedStatement prep = connection.prepareStatement(query)) {

            prep.setInt(1, artistId);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist restored successfully.");
                viewAllArtists();
            } else {
                System.out.println("\nNo artist was restored. Check the artist ID.");
            }

        } catch (SQLException e) {
            System.out.println("Restore Artist Error: " + e.getMessage());
        }
    }

    static void searchArtist(String artistNameKeyword) {

        String query = "SELECT * FROM artists WHERE name LIKE ? AND is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query);
        ) {
            prep.setString(1, "%" + artistNameKeyword + "%");

            try (ResultSet res = prep.executeQuery();) {
                System.out.println("\n----- Artist Search Result -----"); // Table Header
                System.out.printf("%-4s %-20s%n", "ID", "Name");

                boolean hasRows = false;
                while (res.next()) {
                    hasRows = true;
                    int id = res.getInt("id");
                    String name = res.getString("name");

                    System.out.printf("%-4d %-20s%n", id, name);
                }

                if (!hasRows) {
                    System.out.println("No matching active artists found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Artist Error: " + e.getMessage());
        }
    }


    // [SECTION] ALBUMS CRUD
    static void viewAllAlbums() {

        String query = "SELECT albums.id, albums.name, albums.year, artists.name " +
                "FROM artists " +
                "JOIN albums " +
                "ON artists.id = albums.artist_id";

        // Try-with resources automatically closes Connection, Statement and ResultSet
        try (Connection conn = connect();
             Statement stmnt = conn.createStatement(); // Create Statement object to send SQL statement
             ResultSet res = stmnt.executeQuery(query); // Execute query and store the returned rows to resultset
        ) {
            System.out.println("\n----- Albums -----"); // Table Header
            System.out.printf("%-4s %-20s %-10s %-20s%n", "ID", "Album Name", "Year", "Artist Name");

            //  res.next() moves the cursor row-by-row; return false when no more rows remain
            while (res.next()) {
                int id = res.getInt("id");
                String name = res.getString("name");
                int year = res.getInt("year");
                String artistName = res.getString("name");
                // Print each row aligned with the header widths above.
                System.out.printf("%-4d %-20s %-10d %-20s%n", id, name, year, artistName);
            }
        } catch (SQLException e) {
            System.out.println("Read Albums: " + e.getMessage());
        }
    }



    /* 3 Categories of SQL Statement
        - DDL (Data Definition Language): Create Databse, Create Table, Alter Table, Drop Table
        - DML (Data Manipulation Language): INSERT, UPDATE, DELETE (adds, modifies, or removes data).
            Typically, uses PreparedStatement (specially with '?' parameters to prevent SQL injection)
            and executeUpdate(). which returns the nubmer of affected rows (int)
        - DQL (Data Query Language): SELECT (reads/fetches data from the database).
            Uses executeQuery, which returns a ResultSet.
            Typically, uses Statement when there are no parameters.
            NOte: Even for SELECT queries, we still use PreparedStatement whenever there are '?' filters (e.g., WHERE name LIKE ? or WHERE id = ?).
     */

}