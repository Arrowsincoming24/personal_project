package com.bank.fdsimulator.dto;

import com.bank.fdsimulator.entity.LendingTermProfile;
import java.math.BigDecimal;

public class LendingTermProfileDTO {
    private Long id;
    private Long lendingProductId;
    private BigDecimal minAmount;
    private BigDecimal maxAmount;
    private Integer minTermMonths;
    private Integer maxTermMonths;
    private LendingTermProfile.RepaymentFrequency repaymentFrequency;
    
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
    
    public BigDecimal getMinAmount() {
        return minAmount;
    }
    
    public void setMinAmount(BigDecimal minAmount) {
        this.minAmount = minAmount;
    }
    
    public BigDecimal getMaxAmount() {
        return maxAmount;
    }
    
    public void setMaxAmount(BigDecimal maxAmount) {
        this.maxAmount = maxAmount;
    }
    
    public Integer getMinTermMonths() {
        return minTermMonths;
    }
    
    public void setMinTermMonths(Integer minTermMonths) {
        this.minTermMonths = minTermMonths;
    }
    
    public Integer getMaxTermMonths() {
        return maxTermMonths;
    }
    
    public void setMaxTermMonths(Integer maxTermMonths) {
        this.maxTermMonths = maxTermMonths;
    }
    
    public LendingTermProfile.RepaymentFrequency getRepaymentFrequency() {
        return repaymentFrequency;
    }
    
    public void setRepaymentFrequency(LendingTermProfile.RepaymentFrequency repaymentFrequency) {
        this.repaymentFrequency = repaymentFrequency;
    }
}
