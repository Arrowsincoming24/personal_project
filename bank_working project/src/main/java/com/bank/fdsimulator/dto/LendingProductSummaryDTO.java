package com.bank.fdsimulator.dto;

import com.bank.fdsimulator.entity.LendingProduct;

public class LendingProductSummaryDTO {
    private Long id;
    private String productCode;
    private String productName;
    private String description;
    private LendingProduct.ProductStatus status;
    private String currency;
    private LendingProduct.LoanType loanType;
    
    public LendingProductSummaryDTO() {}
    
    public LendingProductSummaryDTO(Long id, String productCode, String productName, 
                                   String description, LendingProduct.ProductStatus status, 
                                   String currency, LendingProduct.LoanType loanType) {
        this.id = id;
        this.productCode = productCode;
        this.productName = productName;
        this.description = description;
        this.status = status;
        this.currency = currency;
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
    
    public LendingProduct.LoanType getLoanType() {
        return loanType;
    }
    
    public void setLoanType(LendingProduct.LoanType loanType) {
        this.loanType = loanType;
    }
}
