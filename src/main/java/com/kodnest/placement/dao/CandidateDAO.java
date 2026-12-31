package com.kodnest.placement.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.kodnest.placement.model.Candidate;
import com.kodnest.placement.util.DBConnection;

public class CandidateDAO {

    public int insert(Candidate c) throws SQLException {

        String sql = "INSERT INTO candidates "
                + "(name, email, qualification, cgpa, backlogs) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, c.getName());
            ps.setString(2, c.getEmail());
            ps.setString(3, c.getQualification());
            ps.setDouble(4, c.getCgpa());
            ps.setInt(5, c.getBacklogs());

            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }

            throw new SQLException("Candidate ID was not generated");
        }
    }

    public List<Candidate> findAll() throws SQLException {

        List<Candidate> result = new ArrayList<>();

        String sql = "SELECT * FROM candidates ORDER BY candidate_id";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                result.add(readCandidate(rs));
            }
        }

        return result;
    }

    public Candidate findById(int id) throws SQLException {

        String sql = "SELECT * FROM candidates WHERE candidate_id = ?";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? readCandidate(rs) : null;
            }
        }
    }

    public boolean update(Candidate c) throws SQLException {

        String sql = "UPDATE candidates SET name=?, email=?, "
                + "qualification=?, cgpa=?, backlogs=? "
                + "WHERE candidate_id=?";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getName());
            ps.setString(2, c.getEmail());
            ps.setString(3, c.getQualification());
            ps.setDouble(4, c.getCgpa());
            ps.setInt(5, c.getBacklogs());
            ps.setInt(6, c.getCandidateId());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {

        String sql = "DELETE FROM candidates WHERE candidate_id = ?";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }

    private Candidate readCandidate(ResultSet rs) throws SQLException {

        return new Candidate(
                rs.getInt("candidate_id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("qualification"),
                rs.getDouble("cgpa"),
                rs.getInt("backlogs")
        );
    }
}
