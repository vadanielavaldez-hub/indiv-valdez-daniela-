package com.joysistvi.s20.recordingapp.main;

import java.sql.*;

public class Main {
    private static final String URL = "jdbc:mysql://localhost:3306/recording_studio_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";

    public static void main(String[] args) {
        viewAllAlbums();
        viewAllSongs();
        viewArchivedAlbums();
        viewArchivedSongs();

    }

    private static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    // ==================== ALBUMS ====================

    static void viewAllAlbums() {
        String sql = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name "
                + "FROM albums "
                + "JOIN artists ON albums.artist_id = artists.id "
                + "WHERE albums.is_archived = 0 "
                + "ORDER BY albums.id";

        try (Connection connection = connect();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {
            System.out.println("\n----- Active Albums -----");
            System.out.printf("%-5s %-30s %-8s %-25s%n", "ID", "Album", "Year", "Artist");
            boolean found = false;
            while (result.next()) {
                found = true;
                System.out.printf("%-5d %-30s %-8d %-25s%n",
                        result.getInt("id"),
                        result.getString("name"),
                        result.getInt("year"),
                        result.getString("artist_name"));
            }
            if (!found) {
                System.out.println("No active albums found.");
            }
        } catch (SQLException e) {
            System.out.println("Could not read albums: " + e.getMessage());
        }
    }

    static void viewAlbumById(int id) {
        String sql = "SELECT albums.id, albums.name, albums.year, albums.is_archived, artists.name AS artist_name "
                + "FROM albums "
                + "JOIN artists ON albums.artist_id = artists.id "
                + "WHERE albums.id = ?";

        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    System.out.printf("Album #%d: %s (%d) | Artist: %s | Archived: %d%n",
                            result.getInt("id"),
                            result.getString("name"),
                            result.getInt("year"),
                            result.getString("artist_name"),
                            result.getInt("is_archived"));
                } else {
                    System.out.println("Album not found for ID: " + id);
                }
            }
        } catch (SQLException e) {
            System.out.println("Could not fetch album by ID: " + e.getMessage());
        }
    }

    static void createAlbum(String name, int year, int artistId) {
        String sql = "INSERT INTO albums (name, year, artist_id) VALUES (?, ?, ?)";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setInt(2, year);
            statement.setInt(3, artistId);
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Album added successfully.");
                viewAllAlbums();
            } else {
                System.out.println("No album was added.");
            }
        } catch (SQLException e) {
            System.out.println("Could not create album: " + e.getMessage());
        }
    }

    static void updateAlbum(int id, String name, int year, int artistId) {
        String sql = "UPDATE albums SET name = ?, year = ?, artist_id = ? WHERE id = ?";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setInt(2, year);
            statement.setInt(3, artistId);
            statement.setInt(4, id);
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Album updated successfully.");
                viewAllAlbums();
            } else {
                System.out.println("Album ID not found; no album was updated.");
            }
        } catch (SQLException e) {
            System.out.println("Could not update album: " + e.getMessage());
        }
    }

    static void deleteAlbum(int id) {
        String sql = "DELETE FROM albums WHERE id = ?";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Album deleted permanently.");
                viewAllAlbums();
            } else {
                System.out.println("Album ID not found; no album was deleted.");
            }
        } catch (SQLException e) {
            System.out.println("Could not delete album (songs may still reference it): " + e.getMessage());
        }
    }

    static void searchAlbums(String keyword) {
        String sql = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name "
                + "FROM albums "
                + "JOIN artists ON albums.artist_id = artists.id "
                + "WHERE albums.name LIKE ? AND albums.is_archived = 0 "
                + "ORDER BY albums.id";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, "%" + keyword + "%");
            try (ResultSet result = statement.executeQuery()) {
                System.out.println("\n----- Album Search Results -----");
                System.out.printf("%-5s %-30s %-8s %-25s%n", "ID", "Album", "Year", "Artist");
                boolean found = false;
                while (result.next()) {
                    found = true;
                    System.out.printf("%-5d %-30s %-8d %-25s%n",
                            result.getInt("id"),
                            result.getString("name"),
                            result.getInt("year"),
                            result.getString("artist_name"));
                }
                if (!found) {
                    System.out.println("No matching active albums found.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Could not search albums: " + e.getMessage());
        }
    }

    static void viewArchivedAlbums() {
        String sql = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name "
                + "FROM albums "
                + "JOIN artists ON albums.artist_id = artists.id "
                + "WHERE albums.is_archived = 1 "
                + "ORDER BY albums.id";
        try (Connection connection = connect();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {
            System.out.println("\n----- Archived Albums -----");
            System.out.printf("%-5s %-30s %-8s %-25s%n", "ID", "Album", "Year", "Artist");
            boolean found = false;
            while (result.next()) {
                found = true;
                System.out.printf("%-5d %-30s %-8d %-25s%n",
                        result.getInt("id"),
                        result.getString("name"),
                        result.getInt("year"),
                        result.getString("artist_name"));
            }
            if (!found) {
                System.out.println("No archived albums found.");
            }
        } catch (SQLException e) {
            System.out.println("Could not read archived albums: " + e.getMessage());
        }
    }

    static void archiveAlbum(int id) {
        String sql = "UPDATE albums SET is_archived = 1 WHERE id = ?";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Album archived successfully.");
                viewAllAlbums();
            } else {
                System.out.println("Album ID not found; no album was archived.");
            }
        } catch (SQLException e) {
            System.out.println("Could not archive album: " + e.getMessage());
        }
    }

    static void restoreAlbum(int id) {
        String sql = "UPDATE albums SET is_archived = 0 WHERE id = ?";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Album restored successfully.");
                viewAllAlbums();
            } else {
                System.out.println("Album ID not found; no album was restored.");
            }
        } catch (SQLException e) {
            System.out.println("Could not restore album: " + e.getMessage());
        }
    }

    // ==================== SONGS ====================

    static void viewAllSongs() {
        String sql = "SELECT songs.id, songs.title, songs.genre, songs.length, "
                + "songs.is_archived, albums.name AS album_name "
                + "FROM songs "
                + "JOIN albums ON songs.album_id = albums.id "
                + "WHERE songs.is_archived = 0 "
                + "ORDER BY songs.id";
        try (Connection connection = connect();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {
            System.out.println("\n----- Active Songs -----");
            System.out.printf("%-5s %-30s %-18s %-10s %-10s %-25s%n",
                    "ID", "Title", "Genre", "Length", "Archived", "Album");
            boolean found = false;
            while (result.next()) {
                found = true;
                System.out.printf("%-5d %-30s %-18s %-10s %-10d %-25s%n",
                        result.getInt("id"),
                        result.getString("title"),
                        result.getString("genre"),
                        result.getString("length"),
                        result.getInt("is_archived"),
                        result.getString("album_name"));
            }
            if (!found) {
                System.out.println("No active songs found.");
            }
        } catch (SQLException e) {
            System.out.println("Could not read songs: " + e.getMessage());
        }
    }

    static void viewSongById(int id) {
        String sql = "SELECT songs.id, songs.title, songs.genre, songs.length, "
                + "songs.is_archived, albums.name AS album_name "
                + "FROM songs "
                + "JOIN albums ON songs.album_id = albums.id "
                + "WHERE songs.id = ?";

        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    System.out.printf("Song #%d: %s | Genre: %s | Length: %s | Album: %s | Archived: %d%n",
                            result.getInt("id"),
                            result.getString("title"),
                            result.getString("genre"),
                            result.getString("length"),
                            result.getString("album_name"),
                            result.getInt("is_archived"));
                } else {
                    System.out.println("Song not found for ID: " + id);
                }
            }
        } catch (SQLException e) {
            System.out.println("Could not fetch song by ID: " + e.getMessage());
        }
    }

    static void createSong(String title, String genre, String length, int albumId) {
        String sql = "INSERT INTO songs (title, genre, length, album_id) VALUES (?, ?, ?, ?)";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, title);
            statement.setString(2, genre);
            statement.setString(3, length);
            statement.setInt(4, albumId);
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Song added successfully.");
                viewAllSongs();
            } else {
                System.out.println("No song was added.");
            }
        } catch (SQLException e) {
            System.out.println("Could not create song: " + e.getMessage());
        }
    }

    static void updateSong(int id, String title, String genre, String length, int albumId) {
        String sql = "UPDATE songs SET title = ?, genre = ?, length = ?, album_id = ? WHERE id = ?";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, title);
            statement.setString(2, genre);
            statement.setString(3, length);
            statement.setInt(4, albumId);
            statement.setInt(5, id);
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Song updated successfully.");
                viewAllSongs();
            } else {
                System.out.println("Song ID not found; no song was updated.");
            }
        } catch (SQLException e) {
            System.out.println("Could not update song: " + e.getMessage());
        }
    }

    static void deleteSong(int id) {
        String sql = "DELETE FROM songs WHERE id = ?";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Song deleted permanently.");
                viewAllSongs();
            } else {
                System.out.println("Song ID not found; no song was deleted.");
            }
        } catch (SQLException e) {
            System.out.println("Could not delete song: " + e.getMessage());
        }
    }

    static void searchSongs(String keyword) {
        String sql = "SELECT songs.id, songs.title, songs.genre, songs.length, "
                + "songs.is_archived, albums.name AS album_name "
                + "FROM songs "
                + "JOIN albums ON songs.album_id = albums.id "
                + "WHERE songs.title LIKE ? AND songs.is_archived = 0 "
                + "ORDER BY songs.id";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, "%" + keyword + "%");
            try (ResultSet result = statement.executeQuery()) {
                System.out.println("\n----- Song Search Results -----");
                System.out.printf("%-5s %-30s %-18s %-10s %-10s %-25s%n",
                        "ID", "Title", "Genre", "Length", "Archived", "Album");
                boolean found = false;
                while (result.next()) {
                    found = true;
                    System.out.printf("%-5d %-30s %-18s %-10s %-10d %-25s%n",
                            result.getInt("id"),
                            result.getString("title"),
                            result.getString("genre"),
                            result.getString("length"),
                            result.getInt("is_archived"),
                            result.getString("album_name"));
                }
                if (!found) {
                    System.out.println("No matching active songs found.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Could not search songs: " + e.getMessage());
        }
    }

    static void viewArchivedSongs() {
        String sql = "SELECT songs.id, songs.title, songs.genre, songs.length, "
                + "songs.is_archived, albums.name AS album_name "
                + "FROM songs "
                + "JOIN albums ON songs.album_id = albums.id "
                + "WHERE songs.is_archived = 1 "
                + "ORDER BY songs.id";
        try (Connection connection = connect();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {
            System.out.println("\n----- Archived Songs -----");
            System.out.printf("%-5s %-30s %-18s %-10s %-10s %-25s%n",
                    "ID", "Title", "Genre", "Length", "Archived", "Album");
            boolean found = false;
            while (result.next()) {
                found = true;
                System.out.printf("%-5d %-30s %-18s %-10s %-10d %-25s%n",
                        result.getInt("id"),
                        result.getString("title"),
                        result.getString("genre"),
                        result.getString("length"),
                        result.getInt("is_archived"),
                        result.getString("album_name"));
            }
            if (!found) {
                System.out.println("No archived songs found.");
            }
        } catch (SQLException e) {
            System.out.println("Could not read archived songs: " + e.getMessage());
        }
    }

    static void archiveSong(int id) {
        String sql = "UPDATE songs SET is_archived = 1 WHERE id = ?";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Song archived successfully.");
                viewAllSongs();
            } else {
                System.out.println("Song ID not found; no song was archived.");
            }
        } catch (SQLException e) {
            System.out.println("Could not archive song: " + e.getMessage());
        }
    }

    static void restoreSong(int id) {
        String sql = "UPDATE songs SET is_archived = 0 WHERE id = ?";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Song restored successfully.");
                viewAllSongs();
            } else {
                System.out.println("Song ID not found; no song was restored.");
            }
        } catch (SQLException e) {
            System.out.println("Could not restore song: " + e.getMessage());
        }
    }
}