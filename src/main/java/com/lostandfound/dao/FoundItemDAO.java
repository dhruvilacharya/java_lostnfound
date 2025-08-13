package com.lostandfound.dao;

import com.lostandfound.model.FoundItem;
import com.lostandfound.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FoundItemDAO {

    public List<FoundItem> getAllFoundItems() {
        List<FoundItem> items = new ArrayList<>();
        String query = "SELECT f.*, finder.name as finder_name, claimer.name as claimer_name " +
                "FROM found_items f " +
                "JOIN users finder ON f.finder_id = finder.id " +
                "LEFT JOIN users claimer ON f.claimed_by_id = claimer.id";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                FoundItem item = new FoundItem(
                        rs.getInt("id"),
                        rs.getString("description"),
                        rs.getString("location"),
                        rs.getDate("found_date"),
                        rs.getInt("finder_id"),
                        rs.getString("status"),
                        rs.getObject("claimed_by_id", Integer.class),
                        rs.getDate("claimed_date")
                );
                item.setFinderName(rs.getString("finder_name"));
                if (rs.getObject("claimed_by_id") != null) {
                    item.setClaimerName(rs.getString("claimer_name"));
                }
                items.add(item);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }

    public FoundItem getFoundItemById(int id) {
        String query = "SELECT f.*, finder.name as finder_name, claimer.name as claimer_name " +
                "FROM found_items f " +
                "JOIN users finder ON f.finder_id = finder.id " +
                "LEFT JOIN users claimer ON f.claimed_by_id = claimer.id " +
                "WHERE f.id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    FoundItem item = new FoundItem(
                            rs.getInt("id"),
                            rs.getString("description"),
                            rs.getString("location"),
                            rs.getDate("found_date"),
                            rs.getInt("finder_id"),
                            rs.getString("status"),
                            rs.getObject("claimed_by_id", Integer.class),
                            rs.getDate("claimed_date")
                    );
                    item.setFinderName(rs.getString("finder_name"));
                    if (rs.getObject("claimed_by_id") != null) {
                        item.setClaimerName(rs.getString("claimer_name"));
                    }
                    return item;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean addFoundItem(FoundItem item) {
        String query = "INSERT INTO found_items (description, location, found_date, finder_id, status, claimed_by_id, claimed_date) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, item.getDescription());
            pstmt.setString(2, item.getLocation());
            pstmt.setDate(3, new java.sql.Date(item.getFoundDate().getTime()));
            pstmt.setInt(4, item.getFinderId());
            pstmt.setString(5, item.getStatus());

            if (item.getClaimedById() != null) {
                pstmt.setInt(6, item.getClaimedById());
                pstmt.setDate(7, item.getClaimedDate() != null ? new java.sql.Date(item.getClaimedDate().getTime()) : null);
            } else {
                pstmt.setNull(6, java.sql.Types.INTEGER);
                pstmt.setNull(7, java.sql.Types.DATE);
            }

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        item.setId(rs.getInt(1));
                    }
                }
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean updateFoundItem(FoundItem item) {
        String query = "UPDATE found_items SET description = ?, location = ?, found_date = ?, finder_id = ?, status = ?, claimed_by_id = ?, claimed_date = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, item.getDescription());
            pstmt.setString(2, item.getLocation());
            pstmt.setDate(3, new java.sql.Date(item.getFoundDate().getTime()));
            pstmt.setInt(4, item.getFinderId());
            pstmt.setString(5, item.getStatus());

            if (item.getClaimedById() != null) {
                pstmt.setInt(6, item.getClaimedById());
                pstmt.setDate(7, item.getClaimedDate() != null ? new java.sql.Date(item.getClaimedDate().getTime()) : null);
            } else {
                pstmt.setNull(6, java.sql.Types.INTEGER);
                pstmt.setNull(7, java.sql.Types.DATE);
            }

            pstmt.setInt(8, item.getId());

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteFoundItem(int id) {
        String query = "DELETE FROM found_items WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean markItemAsClaimed(int itemId, int claimerId) {
        String query = "UPDATE found_items SET status = 'CLAIMED', claimed_by_id = ?, claimed_date = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, claimerId);
            pstmt.setDate(2, new java.sql.Date(new java.util.Date().getTime()));
            pstmt.setInt(3, itemId);

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}