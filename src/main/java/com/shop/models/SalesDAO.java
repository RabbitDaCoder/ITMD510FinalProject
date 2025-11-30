package com.shop.models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class SalesDAO {

    public static ObservableList<Sale> getAllSales() {
        ObservableList<Sale> list = FXCollections.observableArrayList();

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM sales")) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(new Sale(
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        rs.getInt("product_id"),
                        rs.getInt("quantity"),
                        rs.getDouble("total"),
                        rs.getString("created_at")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public static int getTotalSales() {
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT COUNT(*) FROM sales")) {

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public static void addSale(int userId, int productId, int qty, double total) {
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                     "INSERT INTO sales(user_id, product_id, quantity, total) VALUES (?, ?, ?, ?)")) {

            stmt.setInt(1, userId);
            stmt.setInt(2, productId);
            stmt.setInt(3, qty);
            stmt.setDouble(4, total);

            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
