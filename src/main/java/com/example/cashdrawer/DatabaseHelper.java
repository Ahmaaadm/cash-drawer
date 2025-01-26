package com.example.cashdrawer;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DatabaseHelper {
    private static final String URL = "jdbc:sqlite:database.db";

    // Connect to database
    public static Connection connect() {
        try {
            return DriverManager.getConnection(URL);
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
            return null;
        }
    }

    // Drop Tables (for testing only)
//    public static void dropTables() {
//        String dropCashEntry = "DROP TABLE IF EXISTS cashEntry";
//        String dropEmployer = "DROP TABLE IF EXISTS employer";
//
//        try (Connection conn = connect();
//             Statement stmt = conn.createStatement()) {
//            stmt.execute(dropCashEntry);
//            stmt.execute(dropEmployer);
//            System.out.println("Tables dropped successfully.");
//        } catch (SQLException e) {
//            System.out.println("Error dropping tables: " + e.getMessage());
//        }
//    }

    // Create Tables
    public static void createTables() {
//        dropTables();  // Drop tables before creating new ones

        String createEmployerTable = "CREATE TABLE IF NOT EXISTS employer (" +
                "name TEXT PRIMARY KEY)";  // No ID, name is PK

        String createCashEntryTable = "CREATE TABLE IF NOT EXISTS cashEntry (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "cash_amount REAL NOT NULL, " +
                "cash_amount_lbp REAL NOT NULL, " +
                "employer_name TEXT NOT NULL, " +  // Using employer name instead of ID
                "cash_details TEXT, " +
                "cash_date TEXT NOT NULL, " +
                "cash_time TEXT NOT NULL, " +
                "FOREIGN KEY(employer_name) REFERENCES employer(name) ON DELETE CASCADE)";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(createEmployerTable);
            stmt.execute(createCashEntryTable);
            System.out.println("Tables created successfully.");
        } catch (SQLException e) {
            System.out.println("Error creating tables: " + e.getMessage());
        }
    }
    public static ObservableList<String> getEmployers() {
        ObservableList<String> employers = FXCollections.observableArrayList();
        String sql = "SELECT name FROM employer"; // Query to get all employer names

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                employers.add(rs.getString("name")); // Add each employer name to the list
            }

        } catch (SQLException e) {
            System.out.println("Error loading employers: " + e.getMessage());
        }
        System.out.println(employers.toString());

        return employers; // Return the ObservableList
    }
    public static ObservableList<CashEntry> fetchCashEntriesByDay(String day) {
        ObservableList<CashEntry> cashEntries = FXCollections.observableArrayList();

        String sql = "SELECT id, cash_amount, cash_amount_lbp, employer_name, cash_details, cash_date, cash_time " +
                "FROM cashEntry WHERE strftime('%d', cash_date) = ?";  // Filtering by the day

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, day);  // Set the day parameter to match the day in the date

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                // Retrieve data for each field
                int id = rs.getInt("id");
                double amountLBP = rs.getDouble("cash_amount_lbp");
                double amountUSD = rs.getDouble("cash_amount");
                String employer = rs.getString("employer_name");
                String details = rs.getString("cash_details");
                String cashDate = rs.getString("cash_date");
                String cashTime = rs.getString("cash_time");

                // Create CashEntry object and add it to the list
                CashEntry entry = new CashEntry(id, amountLBP, amountUSD, employer, details, cashDate, cashTime);
                cashEntries.add(entry);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return cashEntries;
    }

    // Insert an Employer
    public static void insertEmployer(String name) {
        String sql = "INSERT INTO employer (name) VALUES (?)";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.executeUpdate();
            System.out.println("Employer added: " + name);
        } catch (SQLException e) {
            System.out.println("Error adding employer: " + e.getMessage());
        }
    }

    // Insert a Cash Entry
    public static void insertCashEntry(double cashAmount, double cashAmountLBP, String employerName, String details, String date, String time) {
        String sql = "INSERT INTO cashEntry (cash_amount, cash_amount_lbp, employer_name, cash_details, cash_date, cash_time) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, cashAmount);
            pstmt.setDouble(2, cashAmountLBP);
            pstmt.setString(3, employerName);
            pstmt.setString(4, details);
            pstmt.setString(5, date);
            pstmt.setString(6, time);
            pstmt.executeUpdate();
            System.out.println("Cash entry added for employer: " + employerName);
        } catch (SQLException e) {
            System.out.println("Error adding cash entry: " + e.getMessage());
        }
    }

    public static boolean insertCashEntryWithResult(double cashAmount, double cashAmountLBP, String employerName, String details, String date, String time) {
        String sql = "INSERT INTO cashEntry (cash_amount, cash_amount_lbp, employer_name, cash_details, cash_date, cash_time) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, cashAmount);
            pstmt.setDouble(2, cashAmountLBP);
            pstmt.setString(3, employerName);
            pstmt.setString(4, details);
            pstmt.setString(5, date);
            pstmt.setString(6, time);

            int rowsInserted = pstmt.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("Cash entry successfully added for employer: " + employerName);
                return true;
            } else {
                System.out.println("Cash entry insertion failed.");
                return false;
            }
        } catch (SQLException e) {
            System.out.println("Error adding cash entry: " + e.getMessage());
            return false;
        }
    }

    // Load Employers
    public static void loadEmployers() {
        String sql = "SELECT * FROM employer";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println("Employer: " + rs.getString("name"));
            }
        } catch (SQLException e) {
            System.out.println("Error loading employers: " + e.getMessage());
        }
    }

    // Load Cash Entries (Joining with Employer Name)
    public static void loadCashEntries() {
        String sql = "SELECT * FROM cashEntry";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println("Cash Entry ID: " + rs.getInt("id") +
                        ", Amount: " + rs.getDouble("cash_amount") +
                        ", Amount LBP: " + rs.getDouble("cash_amount_lbp") +
                        ", Employer: " + rs.getString("employer_name") +
                        ", Details: " + rs.getString("cash_details") +
                        ", Date: " + rs.getString("cash_date") +
                        ", Time: " + rs.getString("cash_time"));
            }
        } catch (SQLException e) {
            System.out.println("Error loading cash entries: " + e.getMessage());
        }
    }
    public static void loadCashEntriesByEmployer(String employerName) {
        String sql = "SELECT * FROM cashEntry WHERE employer_name = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, employerName);
            ResultSet rs = pstmt.executeQuery();

            System.out.println("\nCash Entries for Employer: " + employerName);
            boolean hasEntries = false;

            while (rs.next()) {
                hasEntries = true;
                System.out.println("Cash Entry ID: " + rs.getInt("id") +
                        ", Amount: " + rs.getDouble("cash_amount") +
                        ", Amount LBP: " + rs.getDouble("cash_amount_lbp") +
                        ", Details: " + rs.getString("cash_details") +
                        ", Date: " + rs.getString("cash_date") +
                        ", Time: " + rs.getString("cash_time"));
            }

            if (!hasEntries) {
                System.out.println("No cash entries found for this employer.");
            }

        } catch (SQLException e) {
            System.out.println("Error loading cash entries: " + e.getMessage());
        }

    }
    public static void loadCashEntriesForToday() {
        String todayDate = LocalDate.now().format(DateTimeFormatter.ISO_DATE); // Format: YYYY-MM-DD
        String sql = "SELECT * FROM cashEntry WHERE cash_date = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, todayDate);
            ResultSet rs = pstmt.executeQuery();

            System.out.println("\nCash Entries for Today (" + todayDate + "):");
            boolean hasEntries = false;

            while (rs.next()) {
                hasEntries = true;
                System.out.println("Cash Entry ID: " + rs.getInt("id") +
                        ", Amount: " + rs.getDouble("cash_amount") +
                        ", Amount LBP: " + rs.getDouble("cash_amount_lbp") +
                        ", Employer: " + rs.getString("employer_name") +
                        ", Details: " + rs.getString("cash_details") +
                        ", Time: " + rs.getString("cash_time"));
            }

            if (!hasEntries) {
                System.out.println("No cash entries found for today.");
            }

        } catch (SQLException e) {
            System.out.println("Error loading today's cash entries: " + e.getMessage());
        }
    }
    public static String getTotalCashByDate(String date) {
        String query = "SELECT SUM(cash_amount) FROM cashEntry WHERE cash_date = ?";
        double total = 0.0;

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, date);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                total = rs.getDouble(1); // Get total cash amount
            }
        } catch (SQLException e) {
            System.out.println("Error fetching total cash: " + e.getMessage());
        }
        System.out.println(String.valueOf(total));

        return String.valueOf(total); // Convert to string before returning
    }
    public static String getDatabasePath() {
        return new java.io.File("database.db").getAbsolutePath();
    }
    public static Boolean deleteEmployer(String employerName) {
        String query = "DELETE FROM employer WHERE name = ?";
        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, employerName);
            int deleteResult = stmt.executeUpdate();
            return deleteResult > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public static void deleteAllCashEntries() {
        String query = "DELETE FROM cashEntry";
        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            int deleteResult = stmt.executeUpdate();
            System.out.println(deleteResult + " cash entries deleted.");
        } catch (SQLException e) {
            System.out.println("Error deleting all cash entries: " + e.getMessage());
        }
    }
    public static String getTotalCashByMonth(String month) {
        String query = "SELECT SUM(cash_amount) FROM cashEntry WHERE strftime('%m', cash_date) = ?";
        double total = 0.0;

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, month);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                total = rs.getDouble(1); // Get total cash amount for the given month
            }
        } catch (SQLException e) {
            System.out.println("Error fetching total cash for month " + month + ": " + e.getMessage());
        }

        System.out.println("Total cash for month " + month + ": " + total);
        return String.valueOf(total); // Convert to string before returning
    }
    public static void deleteCashEntryById(int id) {
        String sql = "DELETE FROM cashEntry WHERE id = ?";
        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rowsDeleted = pstmt.executeUpdate();
            if (rowsDeleted > 0) {
                System.out.println("Cash entry with ID " + id + " deleted.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // Step 1: Create Tables (Drops and recreates them)
        createTables();

        // Step 2: Insert Example Data
//        insertEmployer("John Doe");
//        insertEmployer("Jane Smith");
//
//        // Step 3: Insert Cash Entries using Employer Name
//        insertCashEntry(1000.0, 1500000.0, "John Doe", "Payment for services", "2025-01-21", "10:00:00");
//        insertCashEntry(20.0, 30000.0, "Jane Smith", "Payment for products", "2025-02-21", "11:00:00");

        // Step 4: Load and Display Employers and Cash Entries
//        System.out.println("\nLoading Employers:");
        //loadEmployers();
//
//        System.out.println("\nLoading Cash Entries:");
//            loadCashEntries();
//        System.out.println("---------------");
//        loadCashEntriesByEmployer("John Doe");
//        loadCashEntriesByEmployer("Jane Smith");
//        loadCashEntriesByEmployer("Unknown Employer");
//        System.out.println("--------------------------");
//        loadCashEntriesForToday();
//          getTotalCashByDate("2025-01-18");
//            getTotalCashByDate("2025-01-20");
        //getEmployers();
//        System.out.println(getDatabasePath());
//        deleteAllCashEntries();
            getTotalCashByMonth("01");

    }
}
