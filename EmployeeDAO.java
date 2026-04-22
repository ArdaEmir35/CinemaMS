package dao;

import db.OnlineDB;
import model.Employee;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    private Connection getConnection() {
        return OnlineDB.connectOnlineDB();
    }

    // ─── LOGIN ─────────────────────────────────────────────────────────────────
    public Employee login(String username, String password) {
        String sql = "SELECT * FROM Group9_Employees WHERE Username = ? AND Password = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapEmployee(rs);
            }
        } catch (SQLException e) {
            System.out.println("Login error: " + e.getMessage());
        }
        return null;
    }

    // ─── CREATE ────────────────────────────────────────────────────────────────
    public boolean addEmployee(Employee emp) {
        String sql = "INSERT INTO Group9_Employees "
                   + "(FirstName, LastName, Position, Email, Phone, Salary, Username, Password, Role) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, emp.getFirstName());
            ps.setString(2, emp.getLastName());
            ps.setString(3, emp.getPosition());
            ps.setString(4, emp.getEmail());
            ps.setString(5, emp.getPhone());
            ps.setDouble(6, emp.getSalary());
            ps.setString(7, emp.getUsername());
            ps.setString(8, emp.getPassword());
            ps.setString(9, emp.getRole());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error adding employee: " + e.getMessage());
            return false;
        }
    }

    // ─── READ ALL ──────────────────────────────────────────────────────────────
    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM Group9_Employees";
        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapEmployee(rs));
        } catch (SQLException e) {
            System.out.println("Error fetching employees: " + e.getMessage());
        }
        return list;
    }

    public Employee getEmployeeById(int id) {
        String sql = "SELECT * FROM Group9_Employees WHERE EmployeeID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapEmployee(rs);
        } catch (SQLException e) {
            System.out.println("Error fetching employee: " + e.getMessage());
        }
        return null;
    }

    // ─── UPDATE ────────────────────────────────────────────────────────────────
    public boolean updateEmployee(Employee emp) {
        String sql = "UPDATE Group9_Employees SET FirstName=?, LastName=?, Position=?, "
                   + "Email=?, Phone=?, Salary=?, Username=?, Password=?, Role=? WHERE EmployeeID=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, emp.getFirstName());
            ps.setString(2, emp.getLastName());
            ps.setString(3, emp.getPosition());
            ps.setString(4, emp.getEmail());
            ps.setString(5, emp.getPhone());
            ps.setDouble(6, emp.getSalary());
            ps.setString(7, emp.getUsername());
            ps.setString(8, emp.getPassword());
            ps.setString(9, emp.getRole());
            ps.setInt(10, emp.getEmployeeId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error updating employee: " + e.getMessage());
            return false;
        }
    }

    // ─── DELETE ────────────────────────────────────────────────────────────────
    public boolean deleteEmployee(int id) {
        String sql = "DELETE FROM Group9_Employees WHERE EmployeeID = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting employee: " + e.getMessage());
            return false;
        }
    }

    // ─── UPDATE PASSWORD ──────────────────────────────────────────────────────
    public boolean updatePassword(int employeeId, String newPassword) {
        String sql = "UPDATE Group9_Employees SET Password=? WHERE EmployeeID=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, newPassword);
            ps.setInt(2, employeeId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error updating password: " + e.getMessage());
            return false;
        }
    }

    private Employee mapEmployee(ResultSet rs) throws SQLException {
        return new Employee(
            rs.getInt("EmployeeID"),
            rs.getString("FirstName"),
            rs.getString("LastName"),
            rs.getString("Position"),
            rs.getString("Email"),
            rs.getString("Phone"),
            rs.getDouble("Salary"),
            rs.getString("Username"),
            rs.getString("Password"),
            rs.getString("Role")
        );
    }
}