package DAO;

import database.DBConnection;
import model.Offers;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OffersDAO {

    public static List<Offers> getAll() {
        List<Offers> list = new ArrayList<>();
        String query = "SELECT * FROM Offers";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Offers(
                        rs.getInt("Hackathon_id"),
                        rs.getInt("Track_id"),
                        rs.getDouble("Prize_money"),
                        rs.getString("Problem_statement")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void main(String[] args) {
    	OffersDAO dao = new OffersDAO();
        List<Offers> list = dao.getAll();
        System.out.println("✅ Total Offers fetched: " + list.size());
        for (Offers o : list) {
            System.out.println(o);
        }
    }
}
