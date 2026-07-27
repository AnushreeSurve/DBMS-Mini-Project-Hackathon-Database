package DAO;

import database.DBConnection;
import model.Mentor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MentorDAO {

    public static List<Mentor> getAll() {
        List<Mentor> list = new ArrayList<>();
        String query = "SELECT * FROM Mentor";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Mentor(
                        rs.getInt("Mentor_id"),
                        rs.getString("Mentor_name"),
                        rs.getString("Expertise"),
                        rs.getString("Email")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void main(String[] args) {
        MentorDAO dao = new MentorDAO();
        List<Mentor> list = dao.getAll();
        System.out.println("✅ Total Mentors: " + list.size());
        for (Mentor m : list) {
            System.out.println(m.getMentor_id() + " | " + m.getName() + " | " + m.getExpertise());
        }
    }
}
