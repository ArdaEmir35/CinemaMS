package dao;

import db.OnlineDB;
import model.Movie;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovieDAO {

    private Connection getConnection() {
        return OnlineDB.connectOnlineDB();
    }

    // ─── CREATE ────────────────────────────────────────────────────────────────
    public boolean addMovie(Movie movie) {
        String sql = "INSERT INTO Group9_Movies (Title, Genre, Duration, Language, Rating, Director, ReleaseYear) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, movie.getTitle());
            ps.setString(2, movie.getGenre());
            ps.setInt(3, movie.getDuration());
            ps.setString(4, movie.getLanguage());
            ps.setString(5, movie.getRating());
            ps.setString(6, movie.getDirector());
            ps.setInt(7, movie.getReleaseYear());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error adding movie: " + e.getMessage());
            return false;
        }
    }

    // ─── READ ALL ──────────────────────────────────────────────────────────────
    public List<Movie> getAllMovies() {
        List<Movie> movies = new ArrayList<>();
        String sql = "SELECT * FROM Group9_Movies";
        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                movies.add(new Movie(
                    rs.getInt("MovieID"),
                    rs.getString("Title"),
                    rs.getString("Genre"),
                    rs.getInt("Duration"),
                    rs.getString("Language"),
                    rs.getString("Rating"),
                    rs.getString("Director"),
                    rs.getInt("ReleaseYear")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching movies: " + e.getMessage());
        }
        return movies;
    }

    // ─── READ BY ID ────────────────────────────────────────────────────────────
    public Movie getMovieById(int id) {
        String sql = "SELECT * FROM Group9_Movies WHERE MovieID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Movie(
                    rs.getInt("MovieID"),
                    rs.getString("Title"),
                    rs.getString("Genre"),
                    rs.getInt("Duration"),
                    rs.getString("Language"),
                    rs.getString("Rating"),
                    rs.getString("Director"),
                    rs.getInt("ReleaseYear")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error fetching movie: " + e.getMessage());
        }
        return null;
    }

    // ─── SEARCH ────────────────────────────────────────────────────────────────
    public List<Movie> searchMovies(String keyword) {
        List<Movie> movies = new ArrayList<>();
        String sql = "SELECT * FROM Group9_Movies WHERE Title LIKE ? OR Genre LIKE ? OR Director LIKE ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            String kw = "%" + keyword + "%";
            ps.setString(1, kw);
            ps.setString(2, kw);
            ps.setString(3, kw);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                movies.add(new Movie(
                    rs.getInt("MovieID"),
                    rs.getString("Title"),
                    rs.getString("Genre"),
                    rs.getInt("Duration"),
                    rs.getString("Language"),
                    rs.getString("Rating"),
                    rs.getString("Director"),
                    rs.getInt("ReleaseYear")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error searching movies: " + e.getMessage());
        }
        return movies;
    }

    // ─── UPDATE ────────────────────────────────────────────────────────────────
    public boolean updateMovie(Movie movie) {
        String sql = "UPDATE Group9_Movies SET Title=?, Genre=?, Duration=?, Language=?, "
                   + "Rating=?, Director=?, ReleaseYear=? WHERE MovieID=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, movie.getTitle());
            ps.setString(2, movie.getGenre());
            ps.setInt(3, movie.getDuration());
            ps.setString(4, movie.getLanguage());
            ps.setString(5, movie.getRating());
            ps.setString(6, movie.getDirector());
            ps.setInt(7, movie.getReleaseYear());
            ps.setInt(8, movie.getMovieId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error updating movie: " + e.getMessage());
            return false;
        }
    }

    // ─── DELETE ────────────────────────────────────────────────────────────────
    public boolean deleteMovie(int id) {
        String sql = "DELETE FROM Group9_Movies WHERE MovieID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting movie: " + e.getMessage());
            return false;
        }
    }
}