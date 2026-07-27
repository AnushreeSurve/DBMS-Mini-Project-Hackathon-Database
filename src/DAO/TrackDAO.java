package DAO;

import database.DBConnection;
import model.Track;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TrackDAO {

    public List<Track> getAll() {
        List<Track> list = new ArrayList<>();
        String query = "SELECT * FROM Track";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Track(
                        rs.getInt("Track_id"),
                        rs.getString("Track_name"),
                        rs.getInt("Hackathon_id"),
                        rs.getString("Description")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void insert(Track t) {
        String query = "INSERT INTO Track (Track_id, Track_name, Hackathon_id) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, t.getTrack_id());
            ps.setString(2, t.getTrack_name());
            ps.setInt(3, t.getHackathon_id());
            ps.setString(4, t.getDescription());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void update(Track t) {
        String query = "UPDATE Track SET Track_name=?, Hackathon_id=? WHERE Track_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, t.getTrack_name());
            ps.setInt(2, t.getHackathon_id());
            ps.setInt(3, t.getTrack_id());
            ps.setString(2, t.getDescription());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        String query = "DELETE FROM Track WHERE Track_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Track> searchByName(String keyword) {
        List<Track> list = new ArrayList<>();
        String query = "SELECT * FROM Track WHERE Track_name LIKE ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Track(
                        rs.getInt("Track_id"),
                        rs.getString("Track_name"),
                        rs.getInt("Hackathon_id"),
                        rs.getString("Description")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void main(String[] args) {
        TrackDAO dao = new TrackDAO();
        List<Track> list = dao.getAll();

        System.out.println("✅ Total Tracks fetched: " + list.size());
        for (Track t : list) {
            System.out.println(t.getTrack_id() + " - " + t.getTrack_name());
        }
    }
}
