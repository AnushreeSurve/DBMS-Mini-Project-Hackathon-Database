package DAO;

import database.DBConnection;
import model.Evaluation;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EvaluationDAO {

    public static List<Evaluation> getAll() {
        List<Evaluation> list = new ArrayList<>();
        String query = "SELECT * FROM Evaluation";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Evaluation(
                        rs.getInt("Eval_id"),
                        rs.getInt("Submission_id"),
                        rs.getInt("Score")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void main(String[] args) {
        EvaluationDAO dao = new EvaluationDAO();
        List<Evaluation> list = dao.getAll();
        System.out.println("✅ Total Evaluations fetched: " + list.size());
        for (Evaluation e : list) {
            System.out.println(e);
        }
    }
}
