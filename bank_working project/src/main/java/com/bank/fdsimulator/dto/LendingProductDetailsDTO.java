package com.bank.fdsimulator.dto;

import com.bank.fdsimulator.entity.LendingProduct;
import java.math.BigDecimal;
import java.util.List;

public class LendingProductDetailsDTO {
    private Long id;
    private String productCode;
    private String productName;
    private String description;
    private LendingProduct.ProductStatus status;
    private String currency;
    private BigDecimal minLoanAmount;
    private BigDecimal maxLoanAmount;
    private Integer minTenureMonths;
    private Integer maxTenureMonths;
    private BigDecimal interestRate;
    private LendingProduct.LoanType loanType;
    private BigDecimal processingFeePercentage;
    private Boolean prepaymentAllowed;
    private BigDecimal prepaymentPenaltyPercentage;
    
    private List<LendingTermProfileDTO> termProfiles;
    private List<LendingRateMatrixDTO> rateMatrices;
    private List<LendingBusinessRuleDTO> businessRules;
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getProductCode() {
        return productCode;
    }
    
    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }
    
    public String getProductName() {
        return productName;
    }
    
    public void setProductName(String productName) {
        this.productName = productName;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public LendingProduct.ProductStatus getStatus() {
        return status;
    }
    
    public void setStatus(LendingProduct.ProductStatus status) {
        this.status = status;
    }
    
    public String getCurrency() {
        return currency;
    }
    
    public void setCurrency(String currency) {
        this.currency = currency;
    }
    
    public BigDecimal getMinLoanAmount() {
        return minLoanAmount;
    }
    
    public void setMinLoanAmount(BigDecimal minLoanAmount) {
        this.minLoanAmount = minLoanAmount;
    }
    
    public BigDecimal getMaxLoanAmount() {
        return maxLoanAmount;
    }
    
    public void setMaxLoanAmount(BigDecimal maxLoanAmount) {
        this.maxLoanAmount = maxLoanAmount;
    }
    
    public Integer getMinTenureMonths() {
        return minTenureMonths;
    }
    
    public void setMinTenureMonths(Integer minTenureMonths) {
        this.minTenureMonths = minTenureMonths;
    }
    
    public Integer getMaxTenureMonths() {
        return maxTenureMonths;
    }
    
    public void setMaxTenureMonths(Integer maxTenureMonths) {
        this.maxTenureMonths = maxTenureMonths;
    }
    
    public BigDecimal getInterestRate() {
        return interestRate;
    }
    
    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }
    
    public LendingProduct.LoanType getLoanType() {
        return loanType;
    }
    
    public void setLoanType(LendingProduct.LoanType loanType) {
        this.loanType = loanType;
    }
    
    public BigDecimal getProcessingFeePercentage() {
        return processingFeePercentage;
    }
    
    public void setProcessingFeePercentage(BigDecimal processingFeePercentage) {
        this.processingFeePercentage = processingFeePercentage;
    }
    
    public Boolean getPrepaymentAllowed() {
        return prepaymentAllowed;
    }
    
    public void setPrepaymentAllowed(Boolean prepaymentAllowed) {
        this.prepaymentAllowed = prepaymentAllowed;
    }
    
    public BigDecimal getPrepaymentPenaltyPercentage() {
        return prepaymentPenaltyPercentage;
    }
    
    public void setPrepaymentPenaltyPercentage(BigDecimal prepaymentPenaltyPercentage) {
        this.prepaymentPenaltyPercentage = prepaymentPenaltyPercentage;
    }
    
    public List<LendingTermProfileDTO> getTermProfiles() {
        return termProfiles;
    }
    
    public void setTermProfiles(List<LendingTermProfileDTO> termProfiles) {
        this.termProfiles = termProfiles;
    }
    
    public List<LendingRateMatrixDTO> getRateMatrices() {
        return rateMatrices;
    }
    
    public void setRateMatrices(List<LendingRateMatrixDTO> rateMatrices) {
        this.rateMatrices = rateMatrices;
    }
    
    public List<LendingBusinessRuleDTO> getBusinessRules() {
        return businessRules;
    }
    
    public void setBusinessRules(List<LendingBusinessRuleDTO> businessRules) {
        this.businessRules = businessRules;
    }
}
