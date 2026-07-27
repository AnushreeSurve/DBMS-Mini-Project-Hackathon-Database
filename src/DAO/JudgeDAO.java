package DAO;

import database.DBConnection;
import model.Judge;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JudgeDAO {

    public static List<Judge> getAll() {
        List<Judge> list = new ArrayList<>();
        String query = "SELECT * FROM Judge";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Judge(
                        rs.getInt("Track_judge_id"),
                        rs.getString("Track_judge_email")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void main(String[] args) {
        JudgeDAO dao = new JudgeDAO();
        List<Judge> list = dao.getAll();
        System.out.println("✅ Total Judges fetched: " + list.size());
        for (Judge j : list) {
            System.out.println(j);
        }
    }
}
