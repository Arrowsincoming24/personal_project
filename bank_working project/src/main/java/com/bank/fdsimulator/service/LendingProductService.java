package com.bank.fdsimulator.service;

import com.bank.fdsimulator.entity.LendingProduct;
import com.bank.fdsimulator.repository.LendingProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LendingProductService {
    
    @Autowired
    private LendingProductRepository lendingProductRepository;
    
    @Cacheable(value = "lendingProducts", key = "'all'")
    public List<LendingProduct> getAllProducts() {
        return lendingProductRepository.findAll();
    }
    
    @Cacheable(value = "lendingProducts", key = "'active'")
    public List<LendingProduct> getActiveProducts() {
        return lendingProductRepository.findByIsActiveTrue();
    }
    
    @Cacheable(value = "lendingProducts", key = "#id")
    public LendingProduct getProductById(Long id) {
        return lendingProductRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lending product not found with id: " + id));
    }
    
    @Cacheable(value = "lendingProducts", key = "'type_' + #loanType")
    public List<LendingProduct> getProductsByType(LendingProduct.LoanType loanType) {
        return lendingProductRepository.findByLoanType(loanType);
    }
    
    @CacheEvict(value = "lendingProducts", allEntries = true)
    public LendingProduct createProduct(LendingProduct product) {
        return lendingProductRepository.save(product);
    }
    
    @Caching(evict = {
        @CacheEvict(value = "lendingProducts", allEntries = true)
    })
    public LendingProduct updateProduct(Long id, LendingProduct product) {
        LendingProduct existingProduct = getProductById(id);
        existingProduct.setProductName(product.getProductName());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setMinLoanAmount(product.getMinLoanAmount());
        existingProduct.setMaxLoanAmount(product.getMaxLoanAmount());
        existingProduct.setMinTenureMonths(product.getMinTenureMonths());
        existingProduct.setMaxTenureMonths(product.getMaxTenureMonths());
        existingProduct.setInterestRate(product.getInterestRate());
        existingProduct.setIsActive(product.getIsActive());
        existingProduct.setLoanType(product.getLoanType());
        existingProduct.setProcessingFeePercentage(product.getProcessingFeePercentage());
        existingProduct.setPrepaymentAllowed(product.getPrepaymentAllowed());
        existingProduct.setPrepaymentPenaltyPercentage(product.getPrepaymentPenaltyPercentage());
        return lendingProductRepository.save(existingProduct);
    }
    
    @CacheEvict(value = "lendingProducts", allEntries = true)
    public void deleteProduct(Long id) {
        lendingProductRepository.deleteById(id);
    }
}
