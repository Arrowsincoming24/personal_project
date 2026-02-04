package com.bank.fdsimulator.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "lending_audit_logs")
public class LendingAuditLog {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lending_product_id", nullable = false)
    private LendingProduct lendingProduct;
    
    @Column(name = "action_by", nullable = false, length = 100)
    private String actionBy;
    
    @Column(name = "action_description", nullable = false, length = 500)
    private String actionDescription;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "action_type", nullable = false, length = 30)
    private AuditAction actionType;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    public enum AuditAction {
        CREATE, UPDATE, DELETE, STATUS_CHANGE, RATE_UPDATE, RULE_UPDATE, SUBSCRIPTION
    }
    
    // Constructors
    public LendingAuditLog() {}
    
    public LendingAuditLog(LendingProduct lendingProduct, String actionBy, 
                          String actionDescription, AuditAction actionType) {
        this.lendingProduct = lendingProduct;
        this.actionBy = actionBy;
        this.actionDescription = actionDescription;
        this.actionType = actionType;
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
    
    public String getActionBy() {
        return actionBy;
    }
    
    public void setActionBy(String actionBy) {
        this.actionBy = actionBy;
    }
    
    public String getActionDescription() {
        return actionDescription;
    }
    
    public void setActionDescription(String actionDescription) {
        this.actionDescription = actionDescription;
    }
    
    public AuditAction getActionType() {
        return actionType;
    }
    
    public void setActionType(AuditAction actionType) {
        this.actionType = actionType;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
