package dao;

import db.OnlineDB;
import model.Screening;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ScreeningDAO {

    private Connection getConnection() {
        return OnlineDB.connectOnlineDB();
    }

    public boolean addScreening(Screening s) {
        String sql = "INSERT INTO Group9_Screenings (MovieID, HallID, ScreeningTime, Price, AvailableSeats) "
                   + "VALUES (?, ?, ?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, s.getMovieId());
            ps.setInt(2, s.getHallId());
            ps.setTimestamp(3, s.getScreeningTime());
            ps.setDouble(4, s.getPrice());
            ps.setInt(5, s.getAvailableSeats());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error adding screening: " + e.getMessage());
            return false;
        }
    }

    public List<Screening> getAllScreenings() {
        List<Screening> list = new ArrayList<>();
        String sql = "SELECT * FROM Group9_Screenings";
        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapScreening(rs));
        } catch (SQLException e) {
            System.out.println("Error fetching screenings: " + e.getMessage());
        }
        return list;
    }

    public List<Screening> getScreeningsByMovie(int movieId) {
        List<Screening> list = new ArrayList<>();
        String sql = "SELECT * FROM Group9_Screenings WHERE MovieID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, movieId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapScreening(rs));
        } catch (SQLException e) {
            System.out.println("Error fetching screenings: " + e.getMessage());
        }
        return list;
    }

    public Screening getScreeningById(int id) {
        String sql = "SELECT * FROM Group9_Screenings WHERE ScreeningID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapScreening(rs);
        } catch (SQLException e) {
            System.out.println("Error fetching screening: " + e.getMessage());
        }
        return null;
    }

    public boolean updateScreening(Screening s) {
        String sql = "UPDATE Group9_Screenings SET MovieID=?, HallID=?, ScreeningTime=?, "
                   + "Price=?, AvailableSeats=? WHERE ScreeningID=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, s.getMovieId());
            ps.setInt(2, s.getHallId());
            ps.setTimestamp(3, s.getScreeningTime());
            ps.setDouble(4, s.getPrice());
            ps.setInt(5, s.getAvailableSeats());
            ps.setInt(6, s.getScreeningId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error updating screening: " + e.getMessage());
            return false;
        }
    }

    public boolean decreaseSeat(int screeningId) {
        String sql = "UPDATE Group9_Screenings SET AvailableSeats = AvailableSeats - 1 "
                   + "WHERE ScreeningID = ? AND AvailableSeats > 0";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, screeningId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error decreasing seat: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteScreening(int id) {
        String sql = "DELETE FROM Group9_Screenings WHERE ScreeningID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting screening: " + e.getMessage());
            return false;
        }
    }

    private Screening mapScreening(ResultSet rs) throws SQLException {
        return new Screening(
            rs.getInt("ScreeningID"),
            rs.getInt("MovieID"),
            rs.getInt("HallID"),
            rs.getTimestamp("ScreeningTime"),
            rs.getDouble("Price"),
            rs.getInt("AvailableSeats")
        );
    }
}