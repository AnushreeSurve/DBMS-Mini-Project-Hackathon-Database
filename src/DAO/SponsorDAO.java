package DAO;

import database.DBConnection;
import model.Sponsor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SponsorDAO {

    public static List<Sponsor> getAll() {
        List<Sponsor> list = new ArrayList<>();
        String query = "SELECT * FROM Sponsor";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Sponsor(
                        rs.getInt("Sponsor_id"),
                        rs.getString("Sponsor_name"),
                        rs.getString("Contact_person"),
                        rs.getString("Email")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void main(String[] args) {
        SponsorDAO dao = new SponsorDAO();
        List<Sponsor> list = dao.getAll();
        System.out.println("✅ Total Sponsors fetched: " + list.size());
        for (Sponsor s : list) {
            System.out.println(s);
        }
    }
}
