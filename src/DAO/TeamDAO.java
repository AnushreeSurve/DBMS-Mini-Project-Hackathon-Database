package DAO;

import database.DBConnection;
import model.Team;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TeamDAO {

    public static List<Team> getAll() {
        List<Team> list = new ArrayList<>();
        String query = "SELECT * FROM Team";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Team(
                        rs.getInt("Team_id"),
                        rs.getString("Team_name"),
                        rs.getInt("Leader_id"),
                        rs.getInt("Track_id"),
                        rs.getInt("Hackathon_id"),
                        rs.getInt("Mentor_id")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void main(String[] args) {
        TeamDAO dao = new TeamDAO();
        List<Team> list = dao.getAll();
        System.out.println("✅ Total Teams: " + list.size());
        for (Team t : list) {
            System.out.println(t.getTeam_id() + " | " + t.getTeam_name());
        }
    }
}
