package com.hdfc.bank.main;

import com.hdfc.bank.models.Loan;
import com.hdfc.bank.models.HomeLoan;
import com.hdfc.bank.models.PersonalLoan;
import com.hdfc.bank.service.LoanService;

public class Main {
    public static void main(String[] args) {
        Loan homeLoan = new HomeLoan(101, "Akshat", 1000000, "Mumbai");
        Loan personalLoan = new PersonalLoan(102, "Neha", 500000, "Education");

        Loan[] loans = { homeLoan, personalLoan };

        for (Loan loan : loans) {
            loan.printDetails();
            System.out.println("EMI calculated: " + loan.calculateEMI());
        }

        System.out.println("\nToString (Implicit): " + homeLoan);
        System.out.println("ToString (Implicit): " + personalLoan);
        System.out.println("\nToString (Explicit):");
        System.out.println(homeLoan.toString());
        System.out.println(personalLoan.toString());

        LoanService loanService = new LoanService();

       // loanService.printEMIDetails(homeLoan);
        //loanService.printEMIDetails(personalLoan);
    }
}


