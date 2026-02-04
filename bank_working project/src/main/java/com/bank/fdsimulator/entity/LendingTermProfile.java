package com.bank.fdsimulator.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "lending_term_profiles")
public class LendingTermProfile {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lending_product_id", nullable = false)
    private LendingProduct lendingProduct;
    
    @Column(name = "min_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal minAmount;
    
    @Column(name = "max_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal maxAmount;
    
    @Column(name = "min_term_months", nullable = false)
    private Integer minTermMonths;
    
    @Column(name = "max_term_months", nullable = false)
    private Integer maxTermMonths;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "repayment_frequency", length = 20)
    private RepaymentFrequency repaymentFrequency;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    public enum RepaymentFrequency {
        MONTHLY, QUARTERLY, HALF_YEARLY, YEARLY
    }
    
    // Constructors
    public LendingTermProfile() {}
    
    public LendingTermProfile(LendingProduct lendingProduct, BigDecimal minAmount, BigDecimal maxAmount,
                             Integer minTermMonths, Integer maxTermMonths, RepaymentFrequency repaymentFrequency) {
        this.lendingProduct = lendingProduct;
        this.minAmount = minAmount;
        this.maxAmount = maxAmount;
        this.minTermMonths = minTermMonths;
        this.maxTermMonths = maxTermMonths;
        this.repaymentFrequency = repaymentFrequency;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public LendingProduct getLendingProduct() {
        return lendingProduct;
    }
    
    public void setLendingProduct(LendingProduct lendingProduct) {
        this.lendingProduct = lendingProduct;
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
    
    public RepaymentFrequency getRepaymentFrequency() {
        return repaymentFrequency;
    }
    
    public void setRepaymentFrequency(RepaymentFrequency repaymentFrequency) {
        this.repaymentFrequency = repaymentFrequency;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
