package com.bank.fdsimulator.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "lending_rate_matrix")
public class LendingRateMatrix {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lending_product_id", nullable = false)
    private LendingProduct lendingProduct;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "customer_type", length = 20, nullable = false)
    private CustomerType customerType;
    
    @Column(name = "term_from_months", nullable = false)
    private Integer termFromMonths;
    
    @Column(name = "term_to_months", nullable = false)
    private Integer termToMonths;
    
    @Column(name = "interest_rate", nullable = false, precision = 5, scale = 2)
    private BigDecimal interestRate;
    
    @Column(name = "effective_from", nullable = false)
    private LocalDate effectiveFrom;
    
    @Column(name = "effective_to")
    private LocalDate effectiveTo;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    public enum CustomerType {
        RETAIL, CORPORATE, SALARIED, SELF_EMPLOYED, SENIOR_CITIZEN, STAFF
    }
    
    // Constructors
    public LendingRateMatrix() {}
    
    public LendingRateMatrix(LendingProduct lendingProduct, CustomerType customerType, Integer termFromMonths,
                     Integer termToMonths, BigDecimal interestRate, LocalDate effectiveFrom) {
        this.lendingProduct = lendingProduct;
        this.customerType = customerType;
        this.termFromMonths = termFromMonths;
        this.termToMonths = termToMonths;
        this.interestRate = interestRate;
        this.effectiveFrom = effectiveFrom;
    }
    
    // Business logic
    public boolean isApplicableFor(Integer termMonths, LocalDate date) {
        boolean termMatch = termMonths >= termFromMonths && termMonths <= termToMonths;
        boolean dateMatch = !date.isBefore(effectiveFrom) && 
                          (effectiveTo == null || !date.isAfter(effectiveTo));
        return termMatch && dateMatch;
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
    
    public CustomerType getCustomerType() {
        return customerType;
    }
    
    public void setCustomerType(CustomerType customerType) {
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
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
