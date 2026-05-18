package dao;

import database.DBConnection;
import model.Candidate;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CandidateDAO {

    public List<Candidate> getAll() throws SQLException {
        List<Candidate> list = new ArrayList<>();
        String sql = "SELECT * FROM recruit";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Candidate c = new Candidate(
                        rs.getInt("id"),
                        rs.getString("nama"),
                        rs.getString("path"),
                        rs.getDouble("writing"),
                        rs.getDouble("coding"),
                        rs.getDouble("interview")
                );
                list.add(c);
            }
        }

        return list;
    }

    public void insert(Candidate c) throws SQLException {
        String sql = "INSERT INTO recruit (nama, path, writing, coding, interview, score, status) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getName());
            ps.setString(2, c.getPath());
            ps.setInt(3, (int) c.getWriting());
            ps.setInt(4, (int) c.getCoding());
            ps.setInt(5, (int) c.getInterview());
            ps.setDouble(6, c.hitungScore());
            ps.setString(7, c.getStatus());
            ps.executeUpdate();
        }
    }

    public void update(Candidate c) throws SQLException {
        String sql = "UPDATE recruit SET nama=?, path=?, writing=?, coding=?, interview=?, score=?, status=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getName());
            ps.setString(2, c.getPath());
            ps.setInt(3, (int) c.getWriting());
            ps.setInt(4, (int) c.getCoding());
            ps.setInt(5, (int) c.getInterview());
            ps.setDouble(6, c.hitungScore());
            ps.setString(7, c.getStatus());
            ps.setInt(8, c.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM recruit WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
