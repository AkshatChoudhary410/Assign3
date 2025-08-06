package com.hdfc.bank.service;

import com.hdfc.bank.models.Loan;
import com.hdfc.bank.models.HomeLoan;
import com.hdfc.bank.models.PersonalLoan;

public class LoanService {

    public void printEMIDetails(Loan loan) {
        loan.printDetails();
    }

    public void printLoanSpecificDetails(Loan loan) {
        if (loan instanceof HomeLoan) {
            HomeLoan homeLoan = (HomeLoan) loan;
            System.out.println("Home Loan Property Address: " + homeLoan.getLoanId());
        } else if (loan instanceof PersonalLoan) {
            PersonalLoan personalLoan = (PersonalLoan) loan;
            System.out.println("Personal Loan Purpose: " + personalLoan.getLoanId());
        }
    }
}
