package com.hdfc.bank.models;

public class PersonalLoan extends Loan {
    private String purpose;


    public PersonalLoan(int loanId, String customerName, double loanAmount, String purpose) {
        super(loanId, customerName, loanAmount);
        this.purpose = purpose;
    }

    @Override
    public double calculateEMI() {
        double annualRate = 0.10; // 10% annual interest
        double monthlyRate = annualRate / 12; // Monthly rate
        int months = 12; // 12-month loan tenure

        double emi = (getLoanAmount() * monthlyRate * Math.pow(1 + monthlyRate, months)) / (Math.pow(1 + monthlyRate, months) - 1);
        return emi;
    }


    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Purpose: " + purpose);
    }

    @Override
    public String toString() {
        return super.toString() + " | Purpose: " + purpose;
    }
}