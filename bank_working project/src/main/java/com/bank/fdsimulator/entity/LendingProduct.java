package com.bank.fdsimulator.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "lending_products")
public class LendingProduct {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "product_code", length = 50, unique = true)
    private String productCode;
    
    @NotBlank(message = "Product name is required")
    @Column(nullable = false, unique = true)
    private String productName;
    
    @Column(length = 500)
    private String description;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20)
    private ProductStatus status = ProductStatus.ACTIVE;
    
    @Column(length = 10, nullable = false)
    private String currency = "INR";
    
    @NotNull(message = "Minimum loan amount is required")
    @DecimalMin(value = "10000.0", message = "Minimum loan amount must be at least 10000")
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal minLoanAmount;
    
    @NotNull(message = "Maximum loan amount is required")
    @DecimalMin(value = "10000.0", message = "Maximum loan amount must be at least 10000")
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal maxLoanAmount;
    
    @NotNull(message = "Minimum tenure is required")
    @Min(value = 1, message = "Minimum tenure must be at least 1 month")
    @Column(nullable = false)
    private Integer minTenureMonths;
    
    @NotNull(message = "Maximum tenure is required")
    @Min(value = 1, message = "Maximum tenure must be at least 1 month")
    @Column(nullable = false)
    private Integer maxTenureMonths;
    
    @NotNull(message = "Interest rate is required")
    @DecimalMin(value = "0.0", message = "Interest rate must be positive")
    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal interestRate;
    
    @Column(nullable = false)
    private Boolean isActive = true;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "loan_type", length = 30)
    private LoanType loanType;
    
    @Column(name = "processing_fee_percentage", precision = 5, scale = 2)
    private BigDecimal processingFeePercentage;
    
    @Column(name = "prepayment_allowed")
    private Boolean prepaymentAllowed = true;
    
    @Column(name = "prepayment_penalty_percentage", precision = 5, scale = 2)
    private BigDecimal prepaymentPenaltyPercentage;
    
    // Corporate-specific fields
    @Column(name = "corporate_only")
    private Boolean corporateOnly = false;
    
    @Column(name = "minimum_credit_score")
    private Integer minimumCreditScore;
    
    @Column(name = "collateral_required")
    private Boolean collateralRequired = false;
    
    // Currency-specific amount ranges
    @Column(precision = 15, scale = 2)
    private BigDecimal minLoanAmountUSD;
    
    @Column(precision = 15, scale = 2)
    private BigDecimal maxLoanAmountUSD;
    
    @Column(precision = 15, scale = 2)
    private BigDecimal minLoanAmountINR;
    
    @Column(precision = 15, scale = 2)
    private BigDecimal maxLoanAmountINR;
    
    @Column(precision = 15, scale = 2)
    private BigDecimal minLoanAmountKWD;
    
    @Column(precision = 15, scale = 2)
    private BigDecimal maxLoanAmountKWD;
    
    // Relationships
    @JsonIgnore
    @OneToMany(mappedBy = "lendingProduct", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LendingTermProfile> termProfiles = new ArrayList<>();
    
    @JsonIgnore
    @OneToMany(mappedBy = "lendingProduct", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LendingRateMatrix> rateMatrices = new ArrayList<>();
    
    @JsonIgnore
    @OneToMany(mappedBy = "lendingProduct", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LendingBusinessRule> businessRules = new ArrayList<>();
    
    @JsonIgnore
    @OneToMany(mappedBy = "lendingProduct", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LendingAuditLog> auditLogs = new ArrayList<>();
    
    @JsonIgnore
    @OneToMany(mappedBy = "lendingProduct", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LoanSubscription> subscriptions = new ArrayList<>();
    
    @CreationTimestamp
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    private LocalDateTime updatedAt;
    
    // Constructors
    public LendingProduct() {}
    
    public LendingProduct(String productName, String description, BigDecimal minLoanAmount, 
                    BigDecimal maxLoanAmount, Integer minTenureMonths, Integer maxTenureMonths, 
                    BigDecimal interestRate, LoanType loanType) {
        this.productName = productName;
        this.description = description;
        this.minLoanAmount = minLoanAmount;
        this.maxLoanAmount = maxLoanAmount;
        this.minTenureMonths = minTenureMonths;
        this.maxTenureMonths = maxTenureMonths;
        this.interestRate = interestRate;
        this.loanType = loanType;
    }
    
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
    
    public ProductStatus getStatus() {
        return status;
    }
    
    public void setStatus(ProductStatus status) {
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
    
    public Boolean getIsActive() {
        return isActive;
    }
    
    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
    
    public LoanType getLoanType() {
        return loanType;
    }
    
    public void setLoanType(LoanType loanType) {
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
    
    public BigDecimal getMinLoanAmountUSD() {
        return minLoanAmountUSD;
    }
    
    public void setMinLoanAmountUSD(BigDecimal minLoanAmountUSD) {
        this.minLoanAmountUSD = minLoanAmountUSD;
    }
    
    public BigDecimal getMaxLoanAmountUSD() {
        return maxLoanAmountUSD;
    }
    
    public void setMaxLoanAmountUSD(BigDecimal maxLoanAmountUSD) {
        this.maxLoanAmountUSD = maxLoanAmountUSD;
    }
    
    public BigDecimal getMinLoanAmountINR() {
        return minLoanAmountINR;
    }
    
    public void setMinLoanAmountINR(BigDecimal minLoanAmountINR) {
        this.minLoanAmountINR = minLoanAmountINR;
    }
    
    public BigDecimal getMaxLoanAmountINR() {
        return maxLoanAmountINR;
    }
    
    public void setMaxLoanAmountINR(BigDecimal maxLoanAmountINR) {
        this.maxLoanAmountINR = maxLoanAmountINR;
    }
    
    public BigDecimal getMinLoanAmountKWD() {
        return minLoanAmountKWD;
    }
    
    public void setMinLoanAmountKWD(BigDecimal minLoanAmountKWD) {
        this.minLoanAmountKWD = minLoanAmountKWD;
    }
    
    public BigDecimal getMaxLoanAmountKWD() {
        return maxLoanAmountKWD;
    }
    
    public void setMaxLoanAmountKWD(BigDecimal maxLoanAmountKWD) {
        this.maxLoanAmountKWD = maxLoanAmountKWD;
    }
    
    public List<LendingTermProfile> getTermProfiles() {
        return termProfiles;
    }
    
    public void setTermProfiles(List<LendingTermProfile> termProfiles) {
        this.termProfiles = termProfiles;
    }
    
    public List<LendingRateMatrix> getRateMatrices() {
        return rateMatrices;
    }
    
    public void setRateMatrices(List<LendingRateMatrix> rateMatrices) {
        this.rateMatrices = rateMatrices;
    }
    
    public List<LendingBusinessRule> getBusinessRules() {
        return businessRules;
    }
    
    public void setBusinessRules(List<LendingBusinessRule> businessRules) {
        this.businessRules = businessRules;
    }
    
    public List<LendingAuditLog> getAuditLogs() {
        return auditLogs;
    }
    
    public void setAuditLogs(List<LendingAuditLog> auditLogs) {
        this.auditLogs = auditLogs;
    }
    
    public List<LoanSubscription> getSubscriptions() {
        return subscriptions;
    }
    
    public void setSubscriptions(List<LoanSubscription> subscriptions) {
        this.subscriptions = subscriptions;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    public Boolean getCorporateOnly() {
        return corporateOnly;
    }
    
    public void setCorporateOnly(Boolean corporateOnly) {
        this.corporateOnly = corporateOnly;
    }
    
    public Integer getMinimumCreditScore() {
        return minimumCreditScore;
    }
    
    public void setMinimumCreditScore(Integer minimumCreditScore) {
        this.minimumCreditScore = minimumCreditScore;
    }
    
    public Boolean getCollateralRequired() {
        return collateralRequired;
    }
    
    public void setCollateralRequired(Boolean collateralRequired) {
        this.collateralRequired = collateralRequired;
    }
    
    // Enums
    public enum ProductStatus {
        ACTIVE, INACTIVE, SUSPENDED, DRAFT
    }
    
    public enum LoanType {
        PERSONAL_LOAN, HOME_LOAN, AUTO_LOAN, EDUCATION_LOAN, BUSINESS_LOAN, GOLD_LOAN
    }
}
