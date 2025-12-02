package com.tcs.boot.restapi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long loanId;
    String borrowerName;
    String dateBorrower;
    double amount;
    int tenure;
    double balanceEMI;
 boolean loanStatus;

    public boolean isLoanStatus() {
        return loanStatus;
    }

    public void setLoanStatus(boolean loanStatus) {
        this.loanStatus = loanStatus;
    }

    public double getBalanceEMI() {
        return balanceEMI;
    }

    public void setBalanceEMI(double balanceEMI) {
        this.balanceEMI = balanceEMI;
    }

    public int getTenure() {
        return tenure;
    }

    public void setTenure(int tenure) {
        this.tenure = tenure;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    public void setBorrowerName(String borrowerName) {
        this.borrowerName = borrowerName;
    }

    public String getDateBorrower() {
        return dateBorrower;
    }

    public void setDateBorrower(String dateBorrower) {
        this.dateBorrower = dateBorrower;
    }

    public long getLoanId() {
        return loanId;
    }

    public void setLoanId(long loanId) {
        this.loanId = loanId;
    }
}
