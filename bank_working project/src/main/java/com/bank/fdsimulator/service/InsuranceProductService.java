package com.bank.fdsimulator.service;

import com.bank.fdsimulator.model.InsuranceProduct;
import com.bank.fdsimulator.repository.InsuranceProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.HashMap;

@Service
public class InsuranceProductService {
    
    @Autowired
    private InsuranceProductRepository insuranceProductRepository;
    
    public List<InsuranceProduct> getAllProducts() {
        return insuranceProductRepository.findAll();
    }
    
    public Optional<InsuranceProduct> getProductById(Long id) {
        return insuranceProductRepository.findById(id);
    }
    
    public List<InsuranceProduct> getProductsByType(String type) {
        return insuranceProductRepository.findByType(type);
    }
    
    public List<InsuranceProduct> getActiveProducts() {
        return insuranceProductRepository.findByStatus("ACTIVE");
    }
    
    public InsuranceProduct createProduct(InsuranceProduct product) {
        return insuranceProductRepository.save(product);
    }
    
    public Optional<InsuranceProduct> updateProduct(Long id, InsuranceProduct productDetails) {
        return insuranceProductRepository.findById(id)
                .map(product -> {
                    product.setProductName(productDetails.getProductName());
                    product.setType(productDetails.getType());
                    product.setCoverage(productDetails.getCoverage());
                    product.setPremium(productDetails.getPremium());
                    product.setTerm(productDetails.getTerm());
                    product.setClaimsPercentage(productDetails.getClaimsPercentage());
                    product.setStatus(productDetails.getStatus());
                    product.setDescription(productDetails.getDescription());
                    product.setFeatures(productDetails.getFeatures());
                    product.setEligibility(productDetails.getEligibility());
                    product.setExclusions(productDetails.getExclusions());
                    product.setDocumentation(productDetails.getDocumentation());
                    product.setMinAge(productDetails.getMinAge());
                    product.setMaxAge(productDetails.getMaxAge());
                    return insuranceProductRepository.save(product);
                });
    }
    
    public boolean deleteProduct(Long id) {
        return insuranceProductRepository.findById(id)
                .map(product -> {
                    insuranceProductRepository.delete(product);
                    return true;
                })
                .orElse(false);
    }
    
    public Map<String, Object> getInsuranceStats() {
        Map<String, Object> stats = new HashMap<>();
        
        List<InsuranceProduct> allProducts = insuranceProductRepository.findAll();
        List<InsuranceProduct> activeProducts = insuranceProductRepository.findByStatus("ACTIVE");
        
        stats.put("totalProducts", allProducts.size());
        stats.put("activeProducts", activeProducts.size());
        stats.put("inactiveProducts", allProducts.size() - activeProducts.size());
        
        // Count by type
        Map<String, Long> productsByType = new HashMap<>();
        productsByType.put("LIFE", insuranceProductRepository.countByType("LIFE"));
        productsByType.put("HEALTH", insuranceProductRepository.countByType("HEALTH"));
        productsByType.put("AUTO", insuranceProductRepository.countByType("AUTO"));
        productsByType.put("HOME", insuranceProductRepository.countByType("HOME"));
        productsByType.put("TRAVEL", insuranceProductRepository.countByType("TRAVEL"));
        stats.put("productsByType", productsByType);
        
        // Average premium and coverage
        if (!activeProducts.isEmpty()) {
            double avgPremium = activeProducts.stream()
                    .mapToLong(InsuranceProduct::getPremium)
                    .average()
                    .orElse(0.0);
            double avgCoverage = activeProducts.stream()
                    .mapToLong(InsuranceProduct::getCoverage)
                    .average()
                    .orElse(0.0);
            
            stats.put("averagePremium", Math.round(avgPremium));
            stats.put("averageCoverage", Math.round(avgCoverage));
        }
        
        return stats;
    }
}
