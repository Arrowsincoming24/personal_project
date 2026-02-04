package com.bank.fdsimulator.dto;

import com.bank.fdsimulator.entity.LendingRateMatrix;
import java.math.BigDecimal;
import java.time.LocalDate;

public class LendingRateMatrixDTO {
    private Long id;
    private Long lendingProductId;
    private LendingRateMatrix.CustomerType customerType;
    private Integer termFromMonths;
    private Integer termToMonths;
    private BigDecimal interestRate;
    private LocalDate effectiveFrom;
    private LocalDate effectiveTo;
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getLendingProductId() {
        return lendingProductId;
    }
    
    public void setLendingProductId(Long lendingProductId) {
        this.lendingProductId = lendingProductId;
    }
    
    public LendingRateMatrix.CustomerType getCustomerType() {
        return customerType;
    }
    
    public void setCustomerType(LendingRateMatrix.CustomerType customerType) {
        this.customerType = customerType;
    }
    
    public Integer getTermFromMonths() {
        return termFromMonths;
    }
    
    public void setTermFromMonths(Integer termFromMonths) {
        this.termFromMonths = termFromMonths;
    }
    
    public Integer getTermToMonths() {
        return termToMonths;
    }
    
    public void setTermToMonths(Integer termToMonths) {
        this.termToMonths = termToMonths;
    }
    
    public BigDecimal getInterestRate() {
        return interestRate;
    }
    
    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }
    
    public LocalDate getEffectiveFrom() {
        return effectiveFrom;
    }
    
    public void setEffectiveFrom(LocalDate effectiveFrom) {
        this.effectiveFrom = effectiveFrom;
    }
    
    public LocalDate getEffectiveTo() {
        return effectiveTo;
    }
    
    public void setEffectiveTo(LocalDate effectiveTo) {
        this.effectiveTo = effectiveTo;
    }
}
