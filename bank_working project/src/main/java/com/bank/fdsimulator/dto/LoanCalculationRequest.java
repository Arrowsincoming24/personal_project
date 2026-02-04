package com.bank.fdsimulator.dto;

import java.math.BigDecimal;

public class LoanCalculationRequest {
    private BigDecimal loanAmount;
    private Integer tenureMonths;
    private BigDecimal interestRate;
    private String repaymentType; // EMI, REDUCING_BALANCE
    
    // Getters and Setters
    public BigDecimal getLoanAmount() {
        return loanAmount;
    }
    
    public void setLoanAmount(BigDecimal loanAmount) {
        this.loanAmount = loanAmount;
    }
    
    public Integer getTenureMonths() {
        return tenureMonths;
    }
    
    public void setTenureMonths(Integer tenureMonths) {
        this.tenureMonths = tenureMonths;
    }
    
    public BigDecimal getInterestRate() {
        return interestRate;
    }
    
    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }
    
    public String getRepaymentType() {
        return repaymentType;
    }
    
    public void setRepaymentType(String repaymentType) {
        this.repaymentType = repaymentType;
    }
}
