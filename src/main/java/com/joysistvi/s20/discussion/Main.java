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

        String query = "SELECT albums.id, albums.name, albums.year, artists`.name " +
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

    // [SECTION] ACTIVITY: ALBUMS (remaining methods)
    static void createAlbum(String name, int year, int artistId) {
        String query = "INSERT INTO albums (name, year, artist_id) VALUES (?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, name);
            prep.setInt(2, year);
            prep.setInt(3, artistId);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nAlbum created successfully.");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album was inserted.");
            }
        } catch (SQLException e) {
            System.out.println("Create Album Error: " + e.getMessage());
        }
    }

    static void updateAlbum(int id, String name, int year, int artistId) {
        String query = "UPDATE albums SET name = ?, year = ?, artist_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, name);
            prep.setInt(2, year);
            prep.setInt(3, artistId);
            prep.setInt(4, id);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nAlbum updated successfully.");
                viewAllAlbums();
            } else {
                System.out.println("\nAlbum ID " + id + " was not found.");
            }
        } catch (SQLException e) {
            System.out.println("Update Album Error: " + e.getMessage());
        }
    }

    static void deleteAlbum(int id) {
        String query = "DELETE FROM albums WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nAlbum deleted successfully.");
                viewAllAlbums();
            } else {
                System.out.println("\nAlbum ID " + id + " was not found.");
            }
        } catch (SQLException e) {
            System.out.println("Delete Album Error: " + e.getMessage());
        }
    }

    static void searchAlbums(String keyword) {
        String query = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.name LIKE ? AND albums.is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + keyword + "%");

            try (ResultSet res = prep.executeQuery()) {
                System.out.println("\n----- Album Search Result -----");
                System.out.printf("%-4s %-25s %-8s %-20s%n", "ID", "Album Name", "Year", "Artist Name");

                boolean hasRows = false;
                while (res.next()) {
                    hasRows = true;
                    System.out.printf("%-4d %-25s %-8d %-20s%n",
                            res.getInt("id"),
                            res.getString("name"),
                            res.getInt("year"),
                            res.getString("artist_name"));
                }
                if (!hasRows) {
                    System.out.println("No matching active albums found.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Search Albums Error: " + e.getMessage());
        }
    }

    static void viewArchivedAlbums() {
        String query = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.is_archived = 1";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Archived Albums -----");
            System.out.printf("%-4s %-25s %-8s %-20s%n", "ID", "Album Name", "Year", "Artist Name");

            boolean hasRows = false;
            while (res.next()) {
                hasRows = true;
                System.out.printf("%-4d %-25s %-8d %-20s%n",
                        res.getInt("id"),
                        res.getString("name"),
                        res.getInt("year"),
                        res.getString("artist_name"));
            }
            if (!hasRows) {
                System.out.println("No archived albums found.");
            }
        } catch (SQLException e) {
            System.out.println("Read Archived Albums Error: " + e.getMessage());
        }
    }

    static void archiveAlbum(int id) {
        String query = "UPDATE albums SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nAlbum archived successfully.");
                viewAllAlbums();
            } else {
                System.out.println("\nAlbum ID " + id + " was not found.");
            }
        } catch (SQLException e) {
            System.out.println("Archive Album Error: " + e.getMessage());
        }
    }

    static void restoreAlbum(int id) {
        String query = "UPDATE albums SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nAlbum restored successfully.");
                viewAllAlbums();
            } else {
                System.out.println("\nAlbum ID " + id + " was not found.");
            }
        } catch (SQLException e) {
            System.out.println("Restore Album Error: " + e.getMessage());
        }
    }

    // [SECTION] ACTIVITY: SONGS
    static void viewAllSongs() {
        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 0";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Active Songs -----");
            System.out.printf("%-4s %-25s %-15s %-8s %-10s %-25s%n",
                    "ID", "Title", "Genre", "Length", "Archived", "Album Name");

            boolean hasRows = false;
            while (res.next()) {
                hasRows = true;
                System.out.printf("%-4d %-25s %-15s %-8s %-10d %-25s%n",
                        res.getInt("id"),
                        res.getString("title"),
                        res.getString("genre"),
                        res.getString("length"),
                        res.getInt("is_archived"),
                        res.getString("album_name"));
            }
            if (!hasRows) {
                System.out.println("No active songs found.");
            }
        } catch (SQLException e) {
            System.out.println("Read Songs Error: " + e.getMessage());
        }
    }

    static void createSong(String title, String genre, String length, int albumId) {
        String query = "INSERT INTO songs (title, genre, length, album_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, title);
            prep.setString(2, genre);
            prep.setString(3, length);
            prep.setInt(4, albumId);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nSong created successfully.");
                viewAllSongs();
            } else {
                System.out.println("\nNo song was inserted.");
            }
        } catch (SQLException e) {
            System.out.println("Create Song Error: " + e.getMessage());
        }
    }

    static void updateSong(int id, String title, String genre, String length, int albumId) {
        String query = "UPDATE songs SET title = ?, genre = ?, length = ?, album_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, title);
            prep.setString(2, genre);
            prep.setString(3, length);
            prep.setInt(4, albumId);
            prep.setInt(5, id);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nSong updated successfully.");
                viewAllSongs();
            } else {
                System.out.println("\nSong ID " + id + " was not found.");
            }
        } catch (SQLException e) {
            System.out.println("Update Song Error: " + e.getMessage());
        }
    }

    static void deleteSong(int id) {
        String query = "DELETE FROM songs WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nSong deleted successfully.");
                viewAllSongs();
            } else {
                System.out.println("\nSong ID " + id + " was not found.");
            }
        } catch (SQLException e) {
            System.out.println("Delete Song Error: " + e.getMessage());
        }
    }

    static void searchSongs(String keyword) {
        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.title LIKE ? AND songs.is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + keyword + "%");

            try (ResultSet res = prep.executeQuery()) {
                System.out.println("\n----- Song Search Result -----");
                System.out.printf("%-4s %-25s %-15s %-8s %-10s %-25s%n",
                        "ID", "Title", "Genre", "Length", "Archived", "Album Name");

                boolean hasRows = false;
                while (res.next()) {
                    hasRows = true;
                    System.out.printf("%-4d %-25s %-15s %-8s %-10d %-25s%n",
                            res.getInt("id"),
                            res.getString("title"),
                            res.getString("genre"),
                            res.getString("length"),
                            res.getInt("is_archived"),
                            res.getString("album_name"));
                }
                if (!hasRows) {
                    System.out.println("No matching active songs found.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Search Songs Error: " + e.getMessage());
        }
    }

    static void viewArchivedSongs() {
        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 1";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Archived Songs -----");
            System.out.printf("%-4s %-25s %-15s %-8s %-10s %-25s%n",
                    "ID", "Title", "Genre", "Length", "Archived", "Album Name");

            boolean hasRows = false;
            while (res.next()) {
                hasRows = true;
                System.out.printf("%-4d %-25s %-15s %-8s %-10d %-25s%n",
                        res.getInt("id"),
                        res.getString("title"),
                        res.getString("genre"),
                        res.getString("length"),
                        res.getInt("is_archived"),
                        res.getString("album_name"));
            }
            if (!hasRows) {
                System.out.println("No archived songs found.");
            }
        } catch (SQLException e) {
            System.out.println("Read Archived Songs Error: " + e.getMessage());
        }
    }

    static void archiveSong(int id) {
        String query = "UPDATE songs SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nSong archived successfully.");
                viewAllSongs();
            } else {
                System.out.println("\nSong ID " + id + " was not found.");
            }
        } catch (SQLException e) {
            System.out.println("Archive Song Error: " + e.getMessage());
        }
    }

    static void restoreSong(int id) {
        String query = "UPDATE songs SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nSong restored successfully.");
                viewAllSongs();
            } else {
                System.out.println("\nSong ID " + id + " was not found.");
            }
        } catch (SQLException e) {
            System.out.println("Restore Song Error: " + e.getMessage());
        }
    }

}