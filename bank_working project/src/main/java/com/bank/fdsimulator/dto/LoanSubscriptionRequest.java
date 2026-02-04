package com.bank.fdsimulator.dto;

import java.math.BigDecimal;

public class LoanSubscriptionRequest {
    private Long lendingProductId;
    private BigDecimal loanAmount;
    private Integer tenureMonths;
    private String currency;
    
    // Getters and Setters
    public Long getLendingProductId() {
        return lendingProductId;
    }
    
    public void setLendingProductId(Long lendingProductId) {
        this.lendingProductId = lendingProductId;
    }
    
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
    
    public String getCurrency() {
        return currency;
    }
    
    public void setCurrency(String currency) {
        this.currency = currency;
    }
}
