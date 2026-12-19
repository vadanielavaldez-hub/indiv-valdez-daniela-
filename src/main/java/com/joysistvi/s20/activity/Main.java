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
        }
        static Connection connect() throws SQLException {
            return DriverManager.getConnection(url, username, password);
        }

        static void viewAllAlbums() {
            String query = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
                    "FROM albums " +
                    "JOIN artists ON albums.artist_id = artists.id " +
                    "WHERE albums.is_archived = 0";

            try (Connection conn = connect();
                 Statement stmnt = conn.createStatement();
                 ResultSet res = stmnt.executeQuery(query)) {

                System.out.println("\n----- Albums -----");
                System.out.printf("%-4s %-25s %-6s %-20s%n", "ID", "Album Name", "Year", "Artist Name");

                boolean hasRows = false;
                while (res.next()) {
                    hasRows = true;
                    System.out.printf("%-4d %-25s %-6d %-20s%n",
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
            String query = "INSERT INTO albums (name, year, artist_id) VALUES (?, ?, ?)";

            try (Connection conn = connect();
                 PreparedStatement prep = conn.prepareStatement(query)) {

                prep.setString(1, name);
                prep.setInt(2, year);
                prep.setInt(3, artistId);
                int rowsAffected = prep.executeUpdate();

                if (rowsAffected > 0) {
                    System.out.println("\nAlbum \"" + name + "\" added successfully!");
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
                    System.out.println("\nAlbum updated successfully!");
                    viewAllAlbums();
                } else {
                    System.out.println("\nNo album was updated. Album ID " + id + " was not found.");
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
                    System.out.println("\nAlbum deleted permanently.");
                    viewAllAlbums();
                } else {
                    System.out.println("\nNo album was deleted. Album ID " + id + " was not found.");
                }
            } catch (SQLException e) {
                System.out.println("Delete Album Error (songs may still reference this album): " + e.getMessage());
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
                    System.out.printf("%-4s %-25s %-6s %-20s%n", "ID", "Album Name", "Year", "Artist Name");

                    boolean hasRows = false;
                    while (res.next()) {
                        hasRows = true;
                        System.out.printf("%-4d %-25s %-6d %-20s%n",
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
                System.out.printf("%-4s %-25s %-6s %-20s%n", "ID", "Album Name", "Year", "Artist Name");

                boolean hasRows = false;
                while (res.next()) {
                    hasRows = true;
                    System.out.printf("%-4d %-25s %-6d %-20s%n",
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
                    System.out.println("\nNo album was archived. Album ID " + id + " was not found.");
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
                    System.out.println("\nNo album was restored. Album ID " + id + " was not found.");
                }
            } catch (SQLException e) {
                System.out.println("Restore Album Error: " + e.getMessage());
            }
        }

        // =========================================================================
        // PART 2: SONGS — CRUD, SEARCH, ARCHIVE, AND RESTORE
        // =========================================================================

        static void viewAllSongs() {
            String query = "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                    "songs.is_archived, albums.name AS album_name " +
                    "FROM songs " +
                    "JOIN albums ON songs.album_id = albums.id " +
                    "WHERE songs.is_archived = 0";

            try (Connection conn = connect();
                 Statement stmnt = conn.createStatement();
                 ResultSet res = stmnt.executeQuery(query)) {

                System.out.println("\n----- Songs -----");
                System.out.printf("%-4s %-25s %-15s %-8s %-10s %-20s%n",
                        "ID", "Title", "Genre", "Length", "Archived", "Album Name");

                boolean hasRows = false;
                while (res.next()) {
                    hasRows = true;
                    System.out.printf("%-4d %-25s %-15s %-8s %-10d %-20s%n",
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
                    System.out.println("\nSong \"" + title + "\" added successfully!");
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
                    System.out.println("\nSong updated successfully!");
                    viewAllSongs();
                } else {
                    System.out.println("\nNo song was updated. Song ID " + id + " was not found.");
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
                    System.out.println("\nSong deleted permanently.");
                    viewAllSongs();
                } else {
                    System.out.println("\nNo song was deleted. Song ID " + id + " was not found.");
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
                    System.out.printf("%-4s %-25s %-15s %-8s %-10s %-20s%n",
                            "ID", "Title", "Genre", "Length", "Archived", "Album Name");

                    boolean hasRows = false;
                    while (res.next()) {
                        hasRows = true;
                        System.out.printf("%-4d %-25s %-15s %-8s %-10d %-20s%n",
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
                System.out.printf("%-4s %-25s %-15s %-8s %-10s %-20s%n",
                        "ID", "Title", "Genre", "Length", "Archived", "Album Name");

                boolean hasRows = false;
                while (res.next()) {
                    hasRows = true;
                    System.out.printf("%-4d %-25s %-15s %-8s %-10d %-20s%n",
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
                    System.out.println("\nNo song was archived. Song ID " + id + " was not found.");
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
                    System.out.println("\nNo song was restored. Song ID " + id + " was not found.");
                }
            } catch (SQLException e) {
                System.out.println("Restore Song Error: " + e.getMessage());
            }
        }

        // =========================================================================
        // OPTIONAL STRETCH GOALS
        // =========================================================================

        static void viewAlbumById(int id) {
            String query = "SELECT albums.id, albums.name, albums.year, albums.is_archived, artists.name AS artist_name " +
                    "FROM albums " +
                    "JOIN artists ON albums.artist_id = artists.id " +
                    "WHERE albums.id = ?";

            try (Connection conn = connect();
                 PreparedStatement prep = conn.prepareStatement(query)) {

                prep.setInt(1, id);
                try (ResultSet res = prep.executeQuery()) {
                    if (res.next()) {
                        System.out.printf("Album #%d: %s (%d) | Artist: %s | Archived: %d%n",
                                res.getInt("id"),
                                res.getString("name"),
                                res.getInt("year"),
                                res.getString("artist_name"),
                                res.getInt("is_archived"));
                    } else {
                        System.out.println("Album ID " + id + " not found.");
                    }
                }
            } catch (SQLException e) {
                System.out.println("View Album By ID Error: " + e.getMessage());
            }
        }

        static void viewSongById(int id) {
            String query = "SELECT songs.id, songs.title, songs.genre, songs.length, songs.is_archived, albums.name AS album_name " +
                    "FROM songs " +
                    "JOIN albums ON songs.album_id = albums.id " +
                    "WHERE songs.id = ?";

            try (Connection conn = connect();
                 PreparedStatement prep = conn.prepareStatement(query)) {

                prep.setInt(1, id);
                try (ResultSet res = prep.executeQuery()) {
                    if (res.next()) {
                        System.out.printf("Song #%d: %s | Genre: %s | Length: %s | Album: %s | Archived: %d%n",
                                res.getInt("id"),
                                res.getString("title"),
                                res.getString("genre"),
                                res.getString("length"),
                                res.getString("album_name"),
                                res.getInt("is_archived"));
                    } else {
                        System.out.println("Song ID " + id + " not found.");
                    }
                }
            } catch (SQLException e) {
                System.out.println("View Song By ID Error: " + e.getMessage());
            }
        }
    }

// [SECTION] ALBUMS CRUD
//    static void viewAllAlbums() {
//        String query = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
//                "FROM albums " +
//                "JOIN artists ON albums.artist_id = artists.id " +
//                "WHERE albums.is_archived = 0";
//
//        try (Connection conn = connect();
//             Statement stmnt = conn.createStatement();
//             ResultSet res = stmnt.executeQuery(query)) {
//
//            System.out.println("\n----- Albums -----");
//            System.out.printf("%-4s %-20s %-10s %-20s%n", "ID", "Album Name", "Year", "Artist Name");
//
//            boolean hasRows = false;
//            while (res.next()) {
//                hasRows = true;
//                int id = res.getInt("id");
//                String name = res.getString("name");
//                int year = res.getInt("year");
//                String artistName = res.getString("artist_name");
//                System.out.printf("%-4d %-20s %-10d %-20s%n", id, name, year, artistName);
//            }
//            if (!hasRows) {
//                System.out.println("No active albums found.");
//            }
//        } catch (SQLException e) {
//            System.out.println("Read Albums: " + e.getMessage());
//        }
//    }