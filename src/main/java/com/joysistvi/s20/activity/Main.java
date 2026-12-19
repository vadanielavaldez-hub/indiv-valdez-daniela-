package com.joysistvi.s20.activity;

import java.sql.*;

public class Main {

    static String url = "jdbc:mysql://localhost:3306/recording_studio_db";
    static String username = "root";
    static String password = "";

    public static void main(String[] args) {
        viewAllAlbums();
        viewAllSongs();
        viewArchivedAlbums();
        viewArchivedSongs();

        // Uncomment ONE operation at a time to test, then comment it back:
        // searchAlbums("Ben");
        // searchSongs("Harana");
        // archiveAlbum(6);
        // restoreAlbum(6);
        // archiveSong(21);
        // restoreSong(21);
        // createAlbum("Test Album", 2026, 1);
        // updateAlbum(6, "Updated Album", 2026, 1);
        // createSong("Test Song", "Pop", "3:45", 6);
        // updateSong(21, "Updated Song", "Pop", "3:50", 6);
        // deleteSong(21);
        // deleteAlbum(6);
        // viewAlbumById(1);
        // viewSongById(1);
    }

    static Connection connect() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    // ==================== ALBUMS ====================

    static void viewAllAlbums() {
        String sql = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.is_archived = 0";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(sql)) {

            System.out.println("\n----- Albums -----");
            System.out.printf("%-4s %-25s %-8s %-25s%n", "ID", "Album Name", "Year", "Artist Name");

            boolean hasRows = false;
            while (res.next()) {
                hasRows = true;
                System.out.printf("%-4d %-25s %-8d %-25s%n",
                        res.getInt("id"),
                        res.getString("name"),
                        res.getInt("year"),
                        res.getString("artist_name"));
            }
            if (!hasRows) {
                System.out.println("No active albums found.");
            }
        } catch (SQLException e) {
            System.out.println("Read Albums Error: " + e.getMessage());
        }
    }

    static void createAlbum(String name, int year, int artistId) {
        String sql = "INSERT INTO albums (name, year, artist_id) VALUES (?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setString(1, name);
            prep.setInt(2, year);
            prep.setInt(3, artistId);

            int rows = prep.executeUpdate();
            if (rows > 0) {
                System.out.println("\nAlbum \"" + name + "\" created successfully.");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album was inserted.");
            }
        } catch (SQLException e) {
            System.out.println("Create Album Error: " + e.getMessage());
        }
    }

    static void updateAlbum(int id, String name, int year, int artistId) {
        String sql = "UPDATE albums SET name = ?, year = ?, artist_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setString(1, name);
            prep.setInt(2, year);
            prep.setInt(3, artistId);
            prep.setInt(4, id);

            int rows = prep.executeUpdate();
            if (rows > 0) {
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
        String sql = "DELETE FROM albums WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setInt(1, id);

            int rows = prep.executeUpdate();
            if (rows > 0) {
                System.out.println("\nAlbum deleted successfully.");
                viewAllAlbums();
            } else {
                System.out.println("\nAlbum ID " + id + " was not found.");
            }
        } catch (SQLException e) {
            System.out.println("Delete Album Error (songs may still reference it): " + e.getMessage());
        }
    }

    static void searchAlbums(String keyword) {
        String sql = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.name LIKE ? AND albums.is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setString(1, "%" + keyword + "%");

            try (ResultSet res = prep.executeQuery()) {
                System.out.println("\n----- Album Search -----");
                System.out.printf("%-4s %-25s %-8s %-25s%n", "ID", "Album Name", "Year", "Artist Name");

                boolean hasRows = false;
                while (res.next()) {
                    hasRows = true;
                    System.out.printf("%-4d %-25s %-8d %-25s%n",
                            res.getInt("id"),
                            res.getString("name"),
                            res.getInt("year"),
                            res.getString("artist_name"));
                }
                if (!hasRows) {
                    System.out.println("No matching active albums found for: " + keyword);
                }
            }
        } catch (SQLException e) {
            System.out.println("Search Albums Error: " + e.getMessage());
        }
    }

    static void viewArchivedAlbums() {
        String sql = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.is_archived = 1";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(sql)) {

            System.out.println("\n----- Archived Albums -----");
            System.out.printf("%-4s %-25s %-8s %-25s%n", "ID", "Album Name", "Year", "Artist Name");

            boolean hasRows = false;
            while (res.next()) {
                hasRows = true;
                System.out.printf("%-4d %-25s %-8d %-25s%n",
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

    static void viewAllArchivedAlbums() {
        viewArchivedAlbums();
    }

    static void archiveAlbum(int id) {
        updateAlbumArchiveFlag(id, 1, "archived");
    }

    static void restoreAlbum(int id) {
        updateAlbumArchiveFlag(id, 0, "restored");
    }

    private static void updateAlbumArchiveFlag(int id, int status, String action) {
        String sql = "UPDATE albums SET is_archived = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setInt(1, status);
            prep.setInt(2, id);

            int rows = prep.executeUpdate();
            if (rows > 0) {
                System.out.println("\nAlbum " + action + " successfully.");
                viewAllAlbums();
            } else {
                System.out.println("\nAlbum ID " + id + " was not found.");
            }
        } catch (SQLException e) {
            System.out.println("Album Archive/Restore Error: " + e.getMessage());
        }
    }

    // ==================== SONGS ====================

    static void viewAllSongs() {
        String sql = "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 0";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(sql)) {

            System.out.println("\n----- Songs -----");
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
        String sql = "INSERT INTO songs (title, genre, length, album_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setString(1, title);
            prep.setString(2, genre);
            prep.setString(3, length);
            prep.setInt(4, albumId);

            int rows = prep.executeUpdate();
            if (rows > 0) {
                System.out.println("\nSong \"" + title + "\" created successfully.");
                viewAllSongs();
            } else {
                System.out.println("\nNo song was inserted.");
            }
        } catch (SQLException e) {
            System.out.println("Create Song Error: " + e.getMessage());
        }
    }

    static void updateSong(int id, String title, String genre, String length, int albumId) {
        String sql = "UPDATE songs SET title = ?, genre = ?, length = ?, album_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setString(1, title);
            prep.setString(2, genre);
            prep.setString(3, length);
            prep.setInt(4, albumId);
            prep.setInt(5, id);

            int rows = prep.executeUpdate();
            if (rows > 0) {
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
        String sql = "DELETE FROM songs WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setInt(1, id);

            int rows = prep.executeUpdate();
            if (rows > 0) {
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
        String sql = "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.title LIKE ? AND songs.is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setString(1, "%" + keyword + "%");

            try (ResultSet res = prep.executeQuery()) {
                System.out.println("\n----- Song Search -----");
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
                    System.out.println("No matching active songs found for: " + keyword);
                }
            }
        } catch (SQLException e) {
            System.out.println("Search Songs Error: " + e.getMessage());
        }
    }

    static void viewArchivedSongs() {
        String sql = "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 1";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(sql)) {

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

    static void viewAllArchivedSongs() {
        viewArchivedSongs();
    }

    static void archiveSong(int id) {
        updateSongArchiveFlag(id, 1, "archived");
    }

    static void restoreSong(int id) {
        updateSongArchiveFlag(id, 0, "restored");
    }

    private static void updateSongArchiveFlag(int id, int status, String action) {
        String sql = "UPDATE songs SET is_archived = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setInt(1, status);
            prep.setInt(2, id);

            int rows = prep.executeUpdate();
            if (rows > 0) {
                System.out.println("\nSong " + action + " successfully.");
                viewAllSongs();
            } else {
                System.out.println("\nSong ID " + id + " was not found.");
            }
        } catch (SQLException e) {
            System.out.println("Song Archive/Restore Error: " + e.getMessage());
        }
    }

    // ==================== OPTIONAL STRETCH ====================

    static void viewAlbumById(int id) {
        String sql = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
                "FROM albums JOIN artists ON albums.artist_id = artists.id WHERE albums.id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setInt(1, id);
            try (ResultSet res = prep.executeQuery()) {
                if (res.next()) {
                    System.out.printf("Album #%d: %s (%d) - %s%n",
                            res.getInt("id"), res.getString("name"),
                            res.getInt("year"), res.getString("artist_name"));
                } else {
                    System.out.println("Album ID " + id + " not found.");
                }
            }
        } catch (SQLException e) {
            System.out.println("View Album By ID Error: " + e.getMessage());
        }
    }

    static void viewSongById(int id) {
        String sql = "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs JOIN albums ON songs.album_id = albums.id WHERE songs.id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setInt(1, id);
            try (ResultSet res = prep.executeQuery()) {
                if (res.next()) {
                    System.out.printf("Song #%d: %s [%s, %s, archived=%d] - Album: %s%n",
                            res.getInt("id"), res.getString("title"),
                            res.getString("genre"), res.getString("length"),
                            res.getInt("is_archived"), res.getString("album_name"));
                } else {
                    System.out.println("Song ID " + id + " not found.");
                }
            }
        } catch (SQLException e) {
            System.out.println("View Song By ID Error: " + e.getMessage());
        }
    }
}