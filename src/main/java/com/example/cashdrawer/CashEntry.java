package com.example.cashdrawer;

import java.text.DecimalFormat;

public class CashEntry {
    private int id;
    private double amountLBP;
    private double amountUSD;
    private String employer;
    private String details;
    private String cashDay;
    private String cashTime;

    // Decimal format for proper number formatting
    private static final DecimalFormat LBP_FORMAT = new DecimalFormat("#,###");
    private static final DecimalFormat USD_FORMAT = new DecimalFormat("#,##0.00"); // Ensures 2 decimal places

    public CashEntry(int id, double amountLBP, double amountUSD, String employer, String details, String cashDay, String cashTime) {
        this.id = id;
        this.amountLBP = amountLBP;
        this.amountUSD = amountUSD;
        this.employer = employer;
        this.details = details;
        this.cashDay = cashDay;
        this.cashTime = cashTime;
    }

    // Getters
    public int getId() {
        return id;
    }

    public double getAmountLBP() {
        return amountLBP;
    }

    public double getAmountUSD() {
        return amountUSD;
    }

    public String getEmployer() {
        return employer;
    }

    public String getDetails() {
        return details;
    }

    public String getCashDay() {
        return cashDay;
    }

    public String getCashTime() {
        return cashTime;
    }

    // Formatted getters for TableView
    public String getFormattedAmountLBP() {
        return LBP_FORMAT.format(amountLBP);
    }

    public String getFormattedAmountUSD() {
        return USD_FORMAT.format(amountUSD);
    }
}
