package com.example.cashdrawer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployerDAO {
    public static void addEmployer(String name) {
        String sql = "INSERT INTO employer (name) VALUES (?)";

        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.executeUpdate();
            System.out.println("Employer added.");
        } catch (SQLException e) {
            System.out.println("Error adding employer: " + e.getMessage());
        }
    }
    public static List<String> getAllEmployers() {
        List<String> employers = new ArrayList<>();
        String sql = "SELECT name FROM employer";

        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                employers.add(rs.getString("name"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching employers: " + e.getMessage());
        }
        return employers;
    }
}
