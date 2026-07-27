package DAO;

import database.DBConnection;
import model.Submission;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SubmissionDAO {

    public static List<Submission> getAll() {
        List<Submission> list = new ArrayList<>();
        String query = "SELECT * FROM Submission";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Submission(
                        rs.getInt("Submission_id"),
                        rs.getInt("Team_id"),
                        rs.getString("Project_title"),
                        rs.getString("Link"),
                        rs.getTimestamp("Submission_time")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void insert(Submission s) {
        String query = "INSERT INTO Submission (Submission_id, Team_id, Project_title, Link, Submission_time) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, s.getSubmission_id());
            ps.setInt(2, s.getTeam_id());
            ps.setString(3, s.getProject_title());
            ps.setString(4, s.getLink());
            ps.setTimestamp(5, s.getSubmission_time());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SubmissionDAO dao = new SubmissionDAO();
        List<Submission> list = dao.getAll();
        System.out.println("✅ Total Submissions fetched: " + list.size());
        for (Submission s : list) {
            System.out.println(s);
        }
    }
}
