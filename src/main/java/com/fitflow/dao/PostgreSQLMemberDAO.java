package com.fitflow.dao;

import com.fitflow.config.DatabaseConfig;
import com.fitflow.model.Member;
import com.fitflow.model.MembershipType;
import com.fitflow.exception.FitFlowException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// PostgreSQL implementation of MemberDAO
public class PostgreSQLMemberDAO implements MemberDAO {

    @Override
    public void addMember(Member member) throws FitFlowException {
        // insert new member into database
        String sql = "INSERT INTO members (id, name, phone, membership_type, start_date, end_date) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, member.getId());
            pstmt.setString(2, member.getName());
            pstmt.setString(3, member.getPhone());
            pstmt.setString(4, member.getMembershipType().name());
            pstmt.setDate(5, Date.valueOf(member.getStartDate()));
            pstmt.setDate(6, Date.valueOf(member.getEndDate()));
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new FitFlowException("Error adding member to database", e);
        }
    }

    @Override
    public void updateMember(Member member) throws FitFlowException {
        // update member information
        String sql = "UPDATE members SET name = ?, phone = ?, membership_type = ?, start_date = ?, end_date = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, member.getName());
            pstmt.setString(2, member.getPhone());
            pstmt.setString(3, member.getMembershipType().name());
            pstmt.setDate(4, Date.valueOf(member.getStartDate()));
            pstmt.setDate(5, Date.valueOf(member.getEndDate()));
            pstmt.setString(6, member.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new FitFlowException("Error updating member in database", e);
        }
    }

    @Override
    public void deleteMember(String id) throws FitFlowException {
        // delete member from database
        String sql = "DELETE FROM members WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new FitFlowException("Error deleting member from database", e);
        }
    }

    @Override
    public Member getMember(String id) throws FitFlowException {
        // get member by id
        String sql = "SELECT * FROM members WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToMember(rs);
                }
            }
        } catch (SQLException e) {
            throw new FitFlowException("Error fetching member from database", e);
        }
        return null;
    }

    @Override
    public List<Member> getAllMembers() throws FitFlowException {
        // get all members from database
        List<Member> members = new ArrayList<>();
        String sql = "SELECT * FROM members";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                members.add(mapResultSetToMember(rs));
            }
        } catch (SQLException e) {
            throw new FitFlowException("Error fetching all members from database", e);
        }
        return members;
    }

    // helper method to convert ResultSet to Member object
    private Member mapResultSetToMember(ResultSet rs) throws SQLException {
        return new Member(
                rs.getString("id"),
                rs.getString("name"),
                rs.getString("phone"),
                MembershipType.valueOf(rs.getString("membership_type")),
                rs.getDate("start_date").toLocalDate(),
                rs.getDate("end_date").toLocalDate()
        );
    }
}
