package com.bank.fdsimulator.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "insurance_products")
public class InsuranceProduct {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String productName;
    
    @Column(nullable = false)
    private String type; // LIFE, HEALTH, AUTO, HOME, TRAVEL
    
    @Column(nullable = false)
    private Long coverage; // Coverage amount in rupees
    
    @Column(nullable = false)
    private Long premium; // Monthly premium in rupees
    
    @Column(nullable = false)
    private String term; // Policy term
    
    @Column
    private Integer claimsPercentage; // Claims settlement percentage
    
    @Column(nullable = false)
    private String status; // ACTIVE, INACTIVE
    
    @Column(nullable = false)
    private String description;
    
    @Column
    private String features;
    
    @Column
    private String eligibility;
    
    @Column
    private String exclusions;
    
    @Column
    private String documentation;
    
    @Column
    private Integer minAge;
    
    @Column
    private Integer maxAge;
    
    @Column
    private LocalDateTime createdDate;
    
    @Column
    private LocalDateTime updatedDate;
    
    @PrePersist
    protected void onCreate() {
        createdDate = LocalDateTime.now();
        updatedDate = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedDate = LocalDateTime.now();
    }
    
    // Constructors
    public InsuranceProduct() {}
    
    public InsuranceProduct(String productName, String type, Long coverage, Long premium, 
                           String term, String status, String description) {
        this.productName = productName;
        this.type = type;
        this.coverage = coverage;
        this.premium = premium;
        this.term = term;
        this.status = status;
        this.description = description;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getProductName() {
        return productName;
    }
    
    public void setProductName(String productName) {
        this.productName = productName;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public Long getCoverage() {
        return coverage;
    }
    
    public void setCoverage(Long coverage) {
        this.coverage = coverage;
    }
    
    public Long getPremium() {
        return premium;
    }
    
    public void setPremium(Long premium) {
        this.premium = premium;
    }
    
    public String getTerm() {
        return term;
    }
    
    public void setTerm(String term) {
        this.term = term;
    }
    
    public Integer getClaimsPercentage() {
        return claimsPercentage;
    }
    
    public void setClaimsPercentage(Integer claimsPercentage) {
        this.claimsPercentage = claimsPercentage;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getFeatures() {
        return features;
    }
    
    public void setFeatures(String features) {
        this.features = features;
    }
    
    public String getEligibility() {
        return eligibility;
    }
    
    public void setEligibility(String eligibility) {
        this.eligibility = eligibility;
    }
    
    public String getExclusions() {
        return exclusions;
    }
    
    public void setExclusions(String exclusions) {
        this.exclusions = exclusions;
    }
    
    public String getDocumentation() {
        return documentation;
    }
    
    public void setDocumentation(String documentation) {
        this.documentation = documentation;
    }
    
    public Integer getMinAge() {
        return minAge;
    }
    
    public void setMinAge(Integer minAge) {
        this.minAge = minAge;
    }
    
    public Integer getMaxAge() {
        return maxAge;
    }
    
    public void setMaxAge(Integer maxAge) {
        this.maxAge = maxAge;
    }
    
    public LocalDateTime getCreatedDate() {
        return createdDate;
    }
    
    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }
    
    public LocalDateTime getUpdatedDate() {
        return updatedDate;
    }
    
    public void setUpdatedDate(LocalDateTime updatedDate) {
        this.updatedDate = updatedDate;
    }
}
