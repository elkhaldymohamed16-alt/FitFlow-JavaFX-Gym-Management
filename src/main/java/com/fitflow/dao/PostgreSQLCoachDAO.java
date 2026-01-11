package com.fitflow.dao;

import com.fitflow.config.DatabaseConfig;
import com.fitflow.model.Coach;
import com.fitflow.exception.FitFlowException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// PostgreSQL implementation of CoachDAO
public class PostgreSQLCoachDAO implements CoachDAO {

    @Override
    public void addCoach(Coach coach) throws FitFlowException {
        // insert new coach into database
        String sql = "INSERT INTO coaches (id, name, specialty, phone) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, coach.getId());
            pstmt.setString(2, coach.getName());
            pstmt.setString(3, coach.getSpecialty());
            pstmt.setString(4, coach.getPhone());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new FitFlowException("Error adding coach to database", e);
        }
    }

    @Override
    public void updateCoach(Coach coach) throws FitFlowException {
        // update coach information
        String sql = "UPDATE coaches SET name = ?, specialty = ?, phone = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, coach.getName());
            pstmt.setString(2, coach.getSpecialty());
            pstmt.setString(3, coach.getPhone());
            pstmt.setString(4, coach.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new FitFlowException("Error updating coach in database", e);
        }
    }

    @Override
    public void deleteCoach(String id) throws FitFlowException {
        // delete coach from database
        String sql = "DELETE FROM coaches WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new FitFlowException("Error deleting coach from database", e);
        }
    }

    @Override
    public Coach getCoach(String id) throws FitFlowException {
        // get coach by id
        String sql = "SELECT * FROM coaches WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Coach(
                            rs.getString("id"),
                            rs.getString("name"),
                            rs.getString("specialty"),
                            rs.getString("phone")
                    );
                }
            }
        } catch (SQLException e) {
            throw new FitFlowException("Error fetching coach from database", e);
        }
        return null;
    }

    @Override
    public List<Coach> getAllCoaches() throws FitFlowException {
        // get all coaches from database
        List<Coach> coaches = new ArrayList<>();
        String sql = "SELECT * FROM coaches";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                coaches.add(new Coach(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getString("specialty"),
                        rs.getString("phone")
                ));
            }
        } catch (SQLException e) {
            throw new FitFlowException("Error fetching all coaches from database", e);
        }
        return coaches;
    }
}
