package com.tcs.boot.restapi.DTO;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class LoanRequest {


    @NotNull(message="borrower name should not null")
    @NotBlank(message="borrower name should not blank")
    String borrowerName;
    @NotBlank
    String dateBorrower;

    @NotNull
    @Min(value=1, message = "value can not be less than 1")
    @Max(value=5000000, message = "value can not be more than 50 lakh")
    double amount;

    @Min(value=12, message = "value can not be less than 12")
    @Max(value=50, message = "value can not be more than 50")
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


}
