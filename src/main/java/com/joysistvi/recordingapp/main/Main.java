package com.joysistvi.recordingapp.main;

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

    }

    static Connection connect() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    // --- ALBUMS ---
    static void viewAllAlbums() {
        String sql = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
                "FROM albums JOIN artists ON albums.artist_id = artists.id WHERE albums.is_archived = 0";
        try (Connection c = connect(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            System.out.println("\n----- Albums -----");
            System.out.printf("%-4s %-25s %-6s %-25s%n", "ID", "Name", "Year", "Artist");
            boolean empty = true;
            while (r.next()) {
                empty = false;
                System.out.printf("%-4d %-25s %-6d %-25s%n",
                        r.getInt("id"), r.getString("name"), r.getInt("year"), r.getString("artist_name"));
            }
            if (empty) System.out.println("No active albums found.");
        } catch (SQLException e) {
            System.out.println("View Albums Error: " + e.getMessage());
        }
    }

    static void createAlbum(String name, int year, int artistId) {
        String sql = "INSERT INTO albums (name, year, artist_id) VALUES (?, ?, ?)";
        try (Connection c = connect(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, name); p.setInt(2, year); p.setInt(3, artistId);
            if (p.executeUpdate() > 0) { System.out.println("Album created."); viewAllAlbums(); }
            else System.out.println("Failed to create album.");
        } catch (SQLException e) { System.out.println("Create Album Error: " + e.getMessage()); }
    }

    static void updateAlbum(int id, String name, int year, int artistId) {
        String sql = "UPDATE albums SET name = ?, year = ?, artist_id = ? WHERE id = ?";
        try (Connection c = connect(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, name); p.setInt(2, year); p.setInt(3, artistId); p.setInt(4, id);
            if (p.executeUpdate() > 0) { System.out.println("Album updated."); viewAllAlbums(); }
            else System.out.println("Album ID " + id + " not found.");
        } catch (SQLException e) { System.out.println("Update Album Error: " + e.getMessage()); }
    }

    static void deleteAlbum(int id) {
        String sql = "DELETE FROM albums WHERE id = ?";
        try (Connection c = connect(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, id);
            if (p.executeUpdate() > 0) { System.out.println("Album deleted."); viewAllAlbums(); }
            else System.out.println("Album ID " + id + " not found.");
        } catch (SQLException e) { System.out.println("Delete Album Error (songs may still reference it): " + e.getMessage()); }
    }

    static void searchAlbums(String keyword) {
        String sql = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
                "FROM albums JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.name LIKE ? AND albums.is_archived = 0";
        try (Connection c = connect(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, "%" + keyword + "%");
            try (ResultSet r = p.executeQuery()) {
                System.out.println("\n----- Album Search -----");
                boolean empty = true;
                while (r.next()) {
                    empty = false;
                    System.out.printf("%-4d %-25s %-6d %-25s%n",
                            r.getInt("id"), r.getString("name"), r.getInt("year"), r.getString("artist_name"));
                }
                if (empty) System.out.println("No matching active albums.");
            }
        } catch (SQLException e) { System.out.println("Search Albums Error: " + e.getMessage()); }
    }

    static void viewArchivedAlbums() {
        String sql = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
                "FROM albums JOIN artists ON albums.artist_id = artists.id WHERE albums.is_archived = 1";
        try (Connection c = connect(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            System.out.println("\n----- Archived Albums -----");
            boolean empty = true;
            while (r.next()) {
                empty = false;
                System.out.printf("%-4d %-25s %-6d %-25s%n",
                        r.getInt("id"), r.getString("name"), r.getInt("year"), r.getString("artist_name"));
            }
            if (empty) System.out.println("No archived albums.");
        } catch (SQLException e) { System.out.println("Archived Albums Error: " + e.getMessage()); }
    }

    static void archiveAlbum(int id) { setAlbumArchived(id, 1, "archived"); }
    static void restoreAlbum(int id) { setAlbumArchived(id, 0, "restored"); }

    private static void setAlbumArchived(int id, int status, String label) {
        String sql = "UPDATE albums SET is_archived = ? WHERE id = ?";
        try (Connection c = connect(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, status); p.setInt(2, id);
            if (p.executeUpdate() > 0) { System.out.println("Album " + label + "."); viewAllAlbums(); }
            else System.out.println("Album ID " + id + " not found.");
        } catch (SQLException e) { System.out.println("Album Archive/Restore Error: " + e.getMessage()); }
    }

    // --- SONGS ---
    static void viewAllSongs() {
        String sql = "SELECT songs.id, songs.title, songs.genre, songs.length, songs.is_archived, albums.name AS album_name " +
                "FROM songs JOIN albums ON songs.album_id = albums.id WHERE songs.is_archived = 0";
        try (Connection c = connect(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            System.out.println("\n----- Songs -----");
            boolean empty = true;
            while (r.next()) {
                empty = false;
                System.out.printf("%-4d %-25s %-12s %-7s %-2d %-25s%n",
                        r.getInt("id"), r.getString("title"), r.getString("genre"),
                        r.getString("length"), r.getInt("is_archived"), r.getString("album_name"));
            }
            if (empty) System.out.println("No active songs found.");
        } catch (SQLException e) { System.out.println("View Songs Error: " + e.getMessage()); }
    }

    static void createSong(String title, String genre, String length, int albumId) {
        String sql = "INSERT INTO songs (title, genre, length, album_id) VALUES (?, ?, ?, ?)";
        try (Connection c = connect(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, title); p.setString(2, genre); p.setString(3, length); p.setInt(4, albumId);
            if (p.executeUpdate() > 0) { System.out.println("Song created."); viewAllSongs(); }
            else System.out.println("Failed to create song.");
        } catch (SQLException e) { System.out.println("Create Song Error: " + e.getMessage()); }
    }

    static void updateSong(int id, String title, String genre, String length, int albumId) {
        String sql = "UPDATE songs SET title = ?, genre = ?, length = ?, album_id = ? WHERE id = ?";
        try (Connection c = connect(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, title); p.setString(2, genre); p.setString(3, length); p.setInt(4, albumId); p.setInt(5, id);
            if (p.executeUpdate() > 0) { System.out.println("Song updated."); viewAllSongs(); }
            else System.out.println("Song ID " + id + " not found.");
        } catch (SQLException e) { System.out.println("Update Song Error: " + e.getMessage()); }
    }

    static void deleteSong(int id) {
        String sql = "DELETE FROM songs WHERE id = ?";
        try (Connection c = connect(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, id);
            if (p.executeUpdate() > 0) { System.out.println("Song deleted."); viewAllSongs(); }
            else System.out.println("Song ID " + id + " not found.");
        } catch (SQLException e) { System.out.println("Delete Song Error: " + e.getMessage()); }
    }

    static void searchSongs(String keyword) {
        String sql = "SELECT songs.id, songs.title, songs.genre, songs.length, songs.is_archived, albums.name AS album_name " +
                "FROM songs JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.title LIKE ? AND songs.is_archived = 0";
        try (Connection c = connect(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, "%" + keyword + "%");
            try (ResultSet r = p.executeQuery()) {
                System.out.println("\n----- Song Search -----");
                boolean empty = true;
                while (r.next()) {
                    empty = false;
                    System.out.printf("%-4d %-25s %-12s %-7s %-2d %-25s%n",
                            r.getInt("id"), r.getString("title"), r.getString("genre"),
                            r.getString("length"), r.getInt("is_archived"), r.getString("album_name"));
                }
                if (empty) System.out.println("No matching active songs.");
            }
        } catch (SQLException e) { System.out.println("Search Songs Error: " + e.getMessage()); }
    }

    static void viewArchivedSongs() {
        String sql = "SELECT songs.id, songs.title, songs.genre, songs.length, songs.is_archived, albums.name AS album_name " +
                "FROM songs JOIN albums ON songs.album_id = albums.id WHERE songs.is_archived = 1";
        try (Connection c = connect(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            System.out.println("\n----- Archived Songs -----");
            boolean empty = true;
            while (r.next()) {
                empty = false;
                System.out.printf("%-4d %-25s %-12s %-7s %-2d %-25s%n",
                        r.getInt("id"), r.getString("title"), r.getString("genre"),
                        r.getString("length"), r.getInt("is_archived"), r.getString("album_name"));
            }
            if (empty) System.out.println("No archived songs.");
        } catch (SQLException e) { System.out.println("Archived Songs Error: " + e.getMessage()); }
    }

    static void archiveSong(int id) { setSongArchived(id, 1, "archived"); }
    static void restoreSong(int id) { setSongArchived(id, 0, "restored"); }

    private static void setSongArchived(int id, int status, String label) {
        String sql = "UPDATE songs SET is_archived = ? WHERE id = ?";
        try (Connection c = connect(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, status); p.setInt(2, id);
            if (p.executeUpdate() > 0) { System.out.println("Song " + label + "."); viewAllSongs(); }
            else System.out.println("Song ID " + id + " not found.");
        } catch (SQLException e) { System.out.println("Song Archive/Restore Error: " + e.getMessage()); }
    }
}