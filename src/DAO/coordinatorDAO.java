	package DAO;

import database.DBConnection;
import model.Coordinator;
import java.sql.*;
import java.util.*;

public class coordinatorDAO {

    // GET ALL Coordinators
    public static List<Coordinator> getAll() {
        List<Coordinator> list = new ArrayList<>();
        String query = "SELECT * FROM Coordinator";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Coordinator c = new Coordinator();
                c.setCoordinator_id(rs.getInt("Coordinator_id"));
                c.setPhone(rs.getString("Coordinator_contact"));
                list.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // INSERT new Coordinator
    public void insert(Coordinator c) {
        String query = "INSERT INTO Coordinator(Name, Email, Phone) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(3, c.getPhone());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // UPDATE existing Coordinator
    public void update(Coordinator c) {
        String query = "UPDATE Coordinator SET Name=?, Email=?, Phone=? WHERE Coordinator_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(3, c.getPhone());
            ps.setInt(4, c.getCoordinator_id());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE by ID
    public void delete(int id) {
        String query = "DELETE FROM Coordinator WHERE Coordinator_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        coordinatorDAO coordDAO = new coordinatorDAO();
        List<Coordinator> coordinators = coordDAO.getAll();
                  System.out.println("📋 Coordinators (" + coordinators.size() + "):");
        for (Coordinator c : coordinators) {
            System.out.println(c.getCoordinator_id());
        }
        System.out.println("---------------------------------------");
    }
    
}
