package dao;

import db.OnlineDB;
import model.Hall;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HallDAO {

    private Connection getConnection() {
        return OnlineDB.connectOnlineDB();
    }

    public boolean addHall(Hall hall) {
        String sql = "INSERT INTO Group9_Halls (HallName, Capacity, HallType) VALUES (?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, hall.getHallName());
            ps.setInt(2, hall.getCapacity());
            ps.setString(3, hall.getHallType());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error adding hall: " + e.getMessage());
            return false;
        }
    }

    public List<Hall> getAllHalls() {
        List<Hall> halls = new ArrayList<>();
        String sql = "SELECT * FROM Group9_Halls";
        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                halls.add(new Hall(
                    rs.getInt("HallID"),
                    rs.getString("HallName"),
                    rs.getInt("Capacity"),
                    rs.getString("HallType")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching halls: " + e.getMessage());
        }
        return halls;
    }

    public Hall getHallById(int id) {
        String sql = "SELECT * FROM Group9_Halls WHERE HallID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Hall(
                    rs.getInt("HallID"),
                    rs.getString("HallName"),
                    rs.getInt("Capacity"),
                    rs.getString("HallType")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error fetching hall: " + e.getMessage());
        }
        return null;
    }

    public boolean updateHall(Hall hall) {
        String sql = "UPDATE Group9_Halls SET HallName=?, Capacity=?, HallType=? WHERE HallID=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, hall.getHallName());
            ps.setInt(2, hall.getCapacity());
            ps.setString(3, hall.getHallType());
            ps.setInt(4, hall.getHallId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error updating hall: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteHall(int id) {
        String sql = "DELETE FROM Group9_Halls WHERE HallID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting hall: " + e.getMessage());
            return false;
        }
    }
}