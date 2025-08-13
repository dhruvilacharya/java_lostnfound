package com.lostandfound.dao;

import com.lostandfound.model.LostItem;
import com.lostandfound.model.User;
import com.lostandfound.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LostItemDAO {

    private UserDAO userDAO = new UserDAO();

    public List<LostItem> getAllLostItems() {
        List<LostItem> items = new ArrayList<>();
        String query = "SELECT l.*, u.name as reporter_name FROM lost_items l " +
                "JOIN users u ON l.user_id = u.id";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                LostItem item = new LostItem(
                        rs.getInt("id"),
                        rs.getString("description"),
                        rs.getString("location"),
                        rs.getDate("lost_date"),
                        rs.getInt("user_id"),
                        rs.getString("status")
                );
                item.setReporterName(rs.getString("reporter_name"));
                items.add(item);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }

    public LostItem getLostItemById(int id) {
        String query = "SELECT l.*, u.name as reporter_name FROM lost_items l " +
                "JOIN users u ON l.user_id = u.id WHERE l.id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    LostItem item = new LostItem(
                            rs.getInt("id"),
                            rs.getString("description"),
                            rs.getString("location"),
                            rs.getDate("lost_date"),
                            rs.getInt("user_id"),
                            rs.getString("status")
                    );
                    item.setReporterName(rs.getString("reporter_name"));
                    return item;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean addLostItem(LostItem item) {
        String query = "INSERT INTO lost_items (description, location, lost_date, user_id, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, item.getDescription());
            pstmt.setString(2, item.getLocation());
            pstmt.setDate(3, new java.sql.Date(item.getLostDate().getTime()));
            pstmt.setInt(4, item.getUserId());
            pstmt.setString(5, item.getStatus());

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

    public boolean updateLostItem(LostItem item) {
        String query = "UPDATE lost_items SET description = ?, location = ?, lost_date = ?, user_id = ?, status = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, item.getDescription());
            pstmt.setString(2, item.getLocation());
            pstmt.setDate(3, new java.sql.Date(item.getLostDate().getTime()));
            pstmt.setInt(4, item.getUserId());
            pstmt.setString(5, item.getStatus());
            pstmt.setInt(6, item.getId());

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteLostItem(int id) {
        String query = "DELETE FROM lost_items WHERE id = ?";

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
}