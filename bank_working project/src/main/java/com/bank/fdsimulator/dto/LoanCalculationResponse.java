package com.bank.fdsimulator.dto;

import java.math.BigDecimal;
import java.util.List;

public class LoanCalculationResponse {
    private BigDecimal loanAmount;
    private Integer tenureMonths;
    private BigDecimal interestRate;
    private BigDecimal monthlyEmi;
    private BigDecimal totalInterest;
    private BigDecimal totalAmount;
    private BigDecimal processingFee;
    private List<EmiScheduleItem> emiSchedule;
    
    public static class EmiScheduleItem {
        private Integer month;
        private BigDecimal emiAmount;
        private BigDecimal principalComponent;
        private BigDecimal interestComponent;
        private BigDecimal outstandingBalance;
        
        public EmiScheduleItem() {}
        
        public EmiScheduleItem(Integer month, BigDecimal emiAmount, BigDecimal principalComponent,
                              BigDecimal interestComponent, BigDecimal outstandingBalance) {
            this.month = month;
            this.emiAmount = emiAmount;
            this.principalComponent = principalComponent;
            this.interestComponent = interestComponent;
            this.outstandingBalance = outstandingBalance;
        }
        
        // Getters and Setters
        public Integer getMonth() {
            return month;
        }
        
        public void setMonth(Integer month) {
            this.month = month;
        }
        
        public BigDecimal getEmiAmount() {
            return emiAmount;
        }
        
        public void setEmiAmount(BigDecimal emiAmount) {
            this.emiAmount = emiAmount;
        }
        
        public BigDecimal getPrincipalComponent() {
            return principalComponent;
        }
        
        public void setPrincipalComponent(BigDecimal principalComponent) {
            this.principalComponent = principalComponent;
        }
        
        public BigDecimal getInterestComponent() {
            return interestComponent;
        }
        
        public void setInterestComponent(BigDecimal interestComponent) {
            this.interestComponent = interestComponent;
        }
        
        public BigDecimal getOutstandingBalance() {
            return outstandingBalance;
        }
        
        public void setOutstandingBalance(BigDecimal outstandingBalance) {
            this.outstandingBalance = outstandingBalance;
        }
    }
    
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
    
    public BigDecimal getMonthlyEmi() {
        return monthlyEmi;
    }
    
    public void setMonthlyEmi(BigDecimal monthlyEmi) {
        this.monthlyEmi = monthlyEmi;
    }
    
    public BigDecimal getTotalInterest() {
        return totalInterest;
    }
    
    public void setTotalInterest(BigDecimal totalInterest) {
        this.totalInterest = totalInterest;
    }
    
    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
    
    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    public BigDecimal getProcessingFee() {
        return processingFee;
    }
    
    public void setProcessingFee(BigDecimal processingFee) {
        this.processingFee = processingFee;
    }
    
    public List<EmiScheduleItem> getEmiSchedule() {
        return emiSchedule;
    }
    
    public void setEmiSchedule(List<EmiScheduleItem> emiSchedule) {
        this.emiSchedule = emiSchedule;
    }
}
