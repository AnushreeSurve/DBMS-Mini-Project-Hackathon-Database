package DAO;

import database.DBConnection;
import model.Student;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // Get all students
    public List<Student> getAll() {
        List<Student> list = new ArrayList<>();
        String query = "SELECT * FROM Student";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student s = new Student(
                        rs.getInt("Roll_no"),
                        rs.getString("Name"),
                        rs.getString("Email"),
                        rs.getString("College"),
                        rs.getInt("Team_id")
                );
                list.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    public boolean checkDuplicate(Student s) {
    	String query = "SELECT * FROM Student WHERE Roll_no = ?";
    	try(Connection conn = DBConnection.getConnection();
    		PreparedStatement ps = conn.prepareStatement(query)) {
    		ps.setInt(1, s.getRoll_no());
    		if(!ps.execute()) {
    			return false;
    		}
    	} catch (SQLException e) {
            e.printStackTrace();
        }
    	return true;
    }

    // Insert a new student
    public void insert(Student s) {
        String query = "INSERT INTO Student (Roll_no, Name, Email, College, Team_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, s.getRoll_no());
            ps.setString(2, s.getName());
            ps.setString(3, s.getEmail());
            ps.setString(4, s.getCollege());
            ps.setInt(5, s.getTeam_id());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Update existing student
    public void update(Student s) {
        String query = "UPDATE Student SET Name=?, Email=?, College=?, Team_id=? WHERE Roll_no=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getCollege());
            ps.setInt(4, s.getTeam_id());
            ps.setInt(5, s.getRoll_no());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete by Roll_no
    public void delete(int roll_no) {
        String query = "DELETE FROM Student WHERE Roll_no=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, roll_no);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Search by name
    public List<Student> searchByName(String keyword) {
        List<Student> list = new ArrayList<>();
        String query = "SELECT * FROM Student WHERE Name LIKE ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Student(
                        rs.getInt("Roll_no"),
                        rs.getString("Name"),
                        rs.getString("Email"),
                        rs.getString("College"),
                        rs.getInt("Team_id")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
        List<Student> list = dao.getAll();

        System.out.println("✅ Total students fetched: " + list.size());
        for (Student s : list) {
            System.out.println(s.getRoll_no() + " - " + s.getName() + " - " + s.getEmail());
        }
    }
}
