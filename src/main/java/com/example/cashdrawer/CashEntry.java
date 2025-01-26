package com.example.cashdrawer;

public class CashEntry {
    private int id;
    private double amountLBP;
    private double amountUSD;
    private String employer;
    private String details;
    private String cashDay;
    private String cashTime;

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
}
