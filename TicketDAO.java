package dao;

import db.OnlineDB;
import model.Ticket;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {

    private Connection getConnection() {
        return OnlineDB.connectOnlineDB();
    }

    public boolean addTicket(Ticket t) {
        String sql = "INSERT INTO Group9_Tickets "
                   + "(ScreeningID, CustomerID, EmployeeID, SeatNumber, TotalPrice, PurchaseTime, Status) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, t.getScreeningId());
            ps.setInt(2, t.getCustomerId());
            ps.setInt(3, t.getEmployeeId());
            ps.setString(4, t.getSeatNumber());
            ps.setDouble(5, t.getTotalPrice());
            ps.setTimestamp(6, t.getPurchaseTime());
            ps.setString(7, t.getStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error adding ticket: " + e.getMessage());
            return false;
        }
    }

    public List<Ticket> getAllTickets() {
        List<Ticket> list = new ArrayList<>();
        String sql = "SELECT * FROM Group9_Tickets";
        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapTicket(rs));
        } catch (SQLException e) {
            System.out.println("Error fetching tickets: " + e.getMessage());
        }
        return list;
    }

    public List<Ticket> getTicketsByCustomer(int customerId) {
        List<Ticket> list = new ArrayList<>();
        String sql = "SELECT * FROM Group9_Tickets WHERE CustomerID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, customerId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapTicket(rs));
        } catch (SQLException e) {
            System.out.println("Error fetching tickets: " + e.getMessage());
        }
        return list;
    }

    public boolean cancelTicket(int ticketId) {
        String sql = "UPDATE Group9_Tickets SET Status='CANCELLED' WHERE TicketID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, ticketId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error cancelling ticket: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteTicket(int id) {
        String sql = "DELETE FROM Group9_Tickets WHERE TicketID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting ticket: " + e.getMessage());
            return false;
        }
    }

    private Ticket mapTicket(ResultSet rs) throws SQLException {
        return new Ticket(
            rs.getInt("TicketID"),
            rs.getInt("ScreeningID"),
            rs.getInt("CustomerID"),
            rs.getInt("EmployeeID"),
            rs.getString("SeatNumber"),
            rs.getDouble("TotalPrice"),
            rs.getTimestamp("PurchaseTime"),
            rs.getString("Status")
        );
    }
}