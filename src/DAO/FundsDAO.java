package DAO;

import database.DBConnection;
import model.Funds;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FundsDAO {

    // Fetch all records from Funds table
    public static List<Funds> getAll() {
        List<Funds> list = new ArrayList<>();
        String query = "SELECT * FROM Funds";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Funds f = new Funds(
                        rs.getString("Sponsorship_tier"),
                        rs.getDouble("Fund_amount"),
                        rs.getInt("Sponsor_id"),
                        rs.getInt("Hackathon_id")
                );
                list.add(f);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ✅ Test method to print data in console
    public static void main(String[] args) {
        FundsDAO dao = new FundsDAO();
        List<Funds> list = dao.getAll();

        System.out.println("✅ Total Funds fetched: " + list.size());
        for (Funds f : list) {
            System.out.println(
                f.getSponsorship_tier() + " | " +
                f.getFund_amount() + " | " +
                f.getSponsor_id() + " | " +
                f.getHackathon_id()
            );
        }
    }
}
