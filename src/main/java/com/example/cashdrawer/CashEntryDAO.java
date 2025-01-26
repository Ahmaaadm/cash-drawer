package com.example.cashdrawer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CashEntryDAO {
    public static void addCashEntry(double cashAmount, double cashAmountLBP, int employerId, String details, String date, String time) {
        String sql = "INSERT INTO cashEntry (cash_amount, cash_amount_lbp, employer_id, cash_details, cash_date, cash_time) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, cashAmount);
            pstmt.setDouble(2, cashAmountLBP);
            pstmt.setInt(3, employerId);
            pstmt.setString(4, details);
            pstmt.setString(5, date);
            pstmt.setString(6, time);
            pstmt.executeUpdate();
            System.out.println("Cash entry added.");
        } catch (SQLException e) {
            System.out.println("Error adding cash entry: " + e.getMessage());
        }
    }
}
