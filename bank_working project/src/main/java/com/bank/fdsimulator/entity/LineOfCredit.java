package com.bank.fdsimulator.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "line_of_credit")
public class LineOfCredit {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(name = "credit_limit", nullable = false, precision = 15, scale = 2)
    private BigDecimal creditLimit;
    
    @Column(name = "available_credit", nullable = false, precision = 15, scale = 2)
    private BigDecimal availableCredit;
    
    @Column(name = "utilized_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal utilizedAmount = BigDecimal.ZERO;
    
    @Column(name = "interest_rate", nullable = false, precision = 5, scale = 2)
    private BigDecimal interestRate;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private LOCStatus status = LOCStatus.PENDING;
    
    @Column(name = "approval_date")
    private LocalDate approvalDate;
    
    @Column(name = "expiry_date")
    private LocalDate expiryDate;
    
    @Column(name = "currency", length = 10)
    private String currency = "INR";
    
    @Column(name = "purpose", length = 500)
    private String purpose;
    
    @Column(name = "collateral_value", precision = 15, scale = 2)
    private BigDecimal collateralValue;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    public enum LOCStatus {
        PENDING, APPROVED, ACTIVE, SUSPENDED, CLOSED, REJECTED
    }
    
    // Constructors
    public LineOfCredit() {}
    
    public LineOfCredit(User user, BigDecimal creditLimit, BigDecimal interestRate) {
        this.user = user;
        this.creditLimit = creditLimit;
        this.availableCredit = creditLimit;
        this.interestRate = interestRate;
    }
    
    // Business methods
    public boolean canDrawdown(BigDecimal amount) {
        return status == LOCStatus.ACTIVE && 
               availableCredit.compareTo(amount) >= 0;
    }
    
    public void drawdown(BigDecimal amount) {
        if (!canDrawdown(amount)) {
            throw new IllegalStateException("Cannot drawdown: insufficient credit or inactive LOC");
        }
        this.utilizedAmount = this.utilizedAmount.add(amount);
        this.availableCredit = this.availableCredit.subtract(amount);
    }
    
    public void repay(BigDecimal amount) {
        if (amount.compareTo(utilizedAmount) > 0) {
            throw new IllegalArgumentException("Repayment amount exceeds utilized amount");
        }
        this.utilizedAmount = this.utilizedAmount.subtract(amount);
        this.availableCredit = this.availableCredit.add(amount);
    }
    
    public BigDecimal getUtilizationPercentage() {
        if (creditLimit.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        return utilizedAmount.divide(creditLimit, 4, java.math.RoundingMode.HALF_UP)
                            .multiply(BigDecimal.valueOf(100));
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public BigDecimal getCreditLimit() {
        return creditLimit;
    }
    
    public void setCreditLimit(BigDecimal creditLimit) {
        this.creditLimit = creditLimit;
    }
    
    public BigDecimal getAvailableCredit() {
        return availableCredit;
    }
    
    public void setAvailableCredit(BigDecimal availableCredit) {
        this.availableCredit = availableCredit;
    }
    
    public BigDecimal getUtilizedAmount() {
        return utilizedAmount;
    }
    
    public void setUtilizedAmount(BigDecimal utilizedAmount) {
        this.utilizedAmount = utilizedAmount;
    }
    
    public BigDecimal getInterestRate() {
        return interestRate;
    }
    
    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }
    
    public LOCStatus getStatus() {
        return status;
    }
    
    public void setStatus(LOCStatus status) {
        this.status = status;
    }
    
    public LocalDate getApprovalDate() {
        return approvalDate;
    }
    
    public void setApprovalDate(LocalDate approvalDate) {
        this.approvalDate = approvalDate;
    }
    
    public LocalDate getExpiryDate() {
        return expiryDate;
    }
    
    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }
    
    public String getCurrency() {
        return currency;
    }
    
    public void setCurrency(String currency) {
        this.currency = currency;
    }
    
    public String getPurpose() {
        return purpose;
    }
    
    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }
    
    public BigDecimal getCollateralValue() {
        return collateralValue;
    }
    
    public void setCollateralValue(BigDecimal collateralValue) {
        this.collateralValue = collateralValue;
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
}
