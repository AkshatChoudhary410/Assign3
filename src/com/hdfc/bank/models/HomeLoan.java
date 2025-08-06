package com.hdfc.bank.models;

public class HomeLoan extends Loan {
    private String propertyAddress;


    public HomeLoan(int loanId, String customerName, double loanAmount, String propertyAddress) {
        super(loanId, customerName, loanAmount);
        this.propertyAddress = propertyAddress;
    }

    @Override
    public double calculateEMI() {
        double annualRate = 0.08; // 8% annual interest
        double monthlyRate = annualRate / 12; // Monthly rate
        int months = 12; // 12-month loan tenure

        double emi = (getLoanAmount() * monthlyRate * Math.pow(1 + monthlyRate, months)) / (Math.pow(1 + monthlyRate, months) - 1);
        return emi;
    }


    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Property Address: " + propertyAddress);
    }

    @Override
    public String toString() {
        return super.toString() + " | Property Address: " + propertyAddress;
    }
}
