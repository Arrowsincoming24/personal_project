package com.bank.fdsimulator.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "lending_business_rules")
public class LendingBusinessRule {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lending_product_id", nullable = false)
    private LendingProduct lendingProduct;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rule_type_id", nullable = false)
    private BusinessRuleType ruleType;
    
    @Column(name = "rule_value", nullable = false, length = 500)
    private String ruleValue;
    
    @Column(name = "effective_from", nullable = false)
    private LocalDate effectiveFrom;
    
    @Column(name = "effective_to")
    private LocalDate effectiveTo;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    // Constructors
    public LendingBusinessRule() {}
    
    public LendingBusinessRule(LendingProduct lendingProduct, BusinessRuleType ruleType, 
                              String ruleValue, LocalDate effectiveFrom) {
        this.lendingProduct = lendingProduct;
        this.ruleType = ruleType;
        this.ruleValue = ruleValue;
        this.effectiveFrom = effectiveFrom;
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
    
    public BusinessRuleType getRuleType() {
        return ruleType;
    }
    
    public void setRuleType(BusinessRuleType ruleType) {
        this.ruleType = ruleType;
    }
    
    public String getRuleValue() {
        return ruleValue;
    }
    
    public void setRuleValue(String ruleValue) {
        this.ruleValue = ruleValue;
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
