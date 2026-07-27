package DAO;

import database.DBConnection;
import model.Hackathon;
import java.sql.*;
import java.util.*;

public class HackathonDAO {

    public static List<Hackathon> getAll() {
        List<Hackathon> list = new ArrayList<>();
        String query = "SELECT * FROM Hackathon";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Hackathon h = new Hackathon();
                h.setHackathon_id(rs.getInt("Hackathon_id"));
                h.setName(rs.getString("Name"));
                h.setTheme(rs.getString("Theme"));
                h.setDate(rs.getDate("Date"));
                h.setVenue(rs.getString("Venue"));
                h.setSponsor_name(rs.getString("Sponsor_name"));
                h.setCoordinator_id(rs.getInt("Coordinator_id"));
                list.add(h);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void insert(Hackathon h) {
        String query = "INSERT INTO Hackathon(Name, Theme, Start_Date, End_Date) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, h.getName());
            ps.setString(2, h.getTheme());
       
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void update(Hackathon h) {
        String query = "UPDATE Hackathon SET Name=?, Theme=?, Start_Date=?, End_Date=? WHERE Hackathon_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, h.getName());
            ps.setString(2, h.getTheme());
      
            ps.setInt(5, h.getHackathon_id());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void delete(int id) {
        String query = "DELETE FROM Hackathon WHERE Hackathon_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        HackathonDAO hackDAO = new HackathonDAO();
        List<Hackathon> hackathons = hackDAO.getAll();
        System.out.println("💻 Hackathons (" + hackathons.size() + "):");
        for (Hackathon h : hackathons) {
            System.out.println(h.getHackathon_id() + " | " + h.getName());
        }
        System.out.println("---------------------------------------");
    }
   
}
