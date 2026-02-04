package com.bank.fdsimulator.service;

import com.bank.fdsimulator.dto.*;
import com.bank.fdsimulator.entity.*;
import com.bank.fdsimulator.entity.LendingProduct.ProductStatus;
import com.bank.fdsimulator.entity.LendingAuditLog.AuditAction;
import com.bank.fdsimulator.entity.LendingRateMatrix.CustomerType;
import com.bank.fdsimulator.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class LendingManagementService {
    
    @Autowired
    private LendingProductRepository lendingProductRepository;
    
    @Autowired
    private LendingTermProfileRepository termProfileRepository;
    
    @Autowired
    private LendingRateMatrixRepository rateMatrixRepository;
    
    @Autowired
    private LendingBusinessRuleRepository businessRuleRepository;
    
    @Autowired
    private BusinessRuleTypeRepository ruleTypeRepository;
    
    @Autowired
    private LendingAuditLogRepository auditLogRepository;
    
    // ==================== Product Management ====================
    
    @Cacheable(value = "lendingProducts", key = "'all'")
    public List<LendingProductSummaryDTO> getAllProducts() {
        return lendingProductRepository.findAll().stream()
            .map(this::convertToSummaryDTO)
            .collect(Collectors.toList());
    }
    
    @Cacheable(value = "lendingProducts", key = "'active'")
    public List<LendingProductSummaryDTO> getActiveProducts() {
        return lendingProductRepository.findByIsActive(true).stream()
            .map(this::convertToSummaryDTO)
            .collect(Collectors.toList());
    }
    
    @Cacheable(value = "lendingProductDetails", key = "#id")
    public LendingProductDetailsDTO getProductDetails(Long id) {
        LendingProduct product = lendingProductRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Lending product not found with id: " + id));
        return convertToDetailsDTO(product);
    }
    
    @Caching(evict = {
        @CacheEvict(value = "lendingProducts", allEntries = true),
        @CacheEvict(value = "lendingProductDetails", allEntries = true)
    })
    public LendingProduct createProduct(LendingProduct product, String createdBy) {
        product.setStatus(ProductStatus.DRAFT);
        LendingProduct saved = lendingProductRepository.save(product);
        
        // Create audit log
        LendingAuditLog auditLog = new LendingAuditLog(saved, createdBy, 
            "Lending product created: " + product.getProductName(), AuditAction.CREATE);
        auditLogRepository.save(auditLog);
        
        return saved;
    }
    
    @Caching(evict = {
        @CacheEvict(value = "lendingProducts", allEntries = true),
        @CacheEvict(value = "lendingProductDetails", key = "#id")
    })
    public LendingProduct updateProduct(Long id, LendingProduct productData, String updatedBy) {
        LendingProduct existing = lendingProductRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Lending product not found with id: " + id));
        
        existing.setProductName(productData.getProductName());
        existing.setDescription(productData.getDescription());
        existing.setCurrency(productData.getCurrency());
        existing.setMinLoanAmount(productData.getMinLoanAmount());
        existing.setMaxLoanAmount(productData.getMaxLoanAmount());
        existing.setMinTenureMonths(productData.getMinTenureMonths());
        existing.setMaxTenureMonths(productData.getMaxTenureMonths());
        existing.setInterestRate(productData.getInterestRate());
        existing.setLoanType(productData.getLoanType());
        existing.setProcessingFeePercentage(productData.getProcessingFeePercentage());
        existing.setPrepaymentAllowed(productData.getPrepaymentAllowed());
        existing.setPrepaymentPenaltyPercentage(productData.getPrepaymentPenaltyPercentage());
        
        LendingProduct updated = lendingProductRepository.save(existing);
        
        // Create audit log
        LendingAuditLog auditLog = new LendingAuditLog(updated, updatedBy,
            "Lending product updated: " + existing.getProductName(), AuditAction.UPDATE);
        auditLogRepository.save(auditLog);
        
        return updated;
    }
    
    @Caching(evict = {
        @CacheEvict(value = "lendingProducts", allEntries = true),
        @CacheEvict(value = "lendingProductDetails", key = "#id")
    })
    public void deleteProduct(Long id, String deletedBy) {
        LendingProduct product = lendingProductRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Lending product not found with id: " + id));
        
        // Create audit log before deletion
        LendingAuditLog auditLog = new LendingAuditLog(product, deletedBy,
            "Lending product deleted: " + product.getProductName(), AuditAction.DELETE);
        auditLogRepository.save(auditLog);
        
        lendingProductRepository.deleteById(id);
    }
    
    public LendingProduct changeStatus(Long id, ProductStatus status, String updatedBy) {
        LendingProduct product = lendingProductRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Lending product not found with id: " + id));
        
        ProductStatus oldStatus = product.getStatus();
        product.setStatus(status);
        LendingProduct updated = lendingProductRepository.save(product);
        
        // Create audit log
        LendingAuditLog auditLog = new LendingAuditLog(updated, updatedBy,
            "Status changed from " + oldStatus + " to " + status, AuditAction.STATUS_CHANGE);
        auditLogRepository.save(auditLog);
        
        return updated;
    }
    
    // ==================== Term Profile Management ====================
    
    public LendingTermProfileDTO addTermProfile(Long productId, LendingTermProfileDTO dto) {
        LendingProduct product = lendingProductRepository.findById(productId)
            .orElseThrow(() -> new RuntimeException("Lending product not found with id: " + productId));
        
        LendingTermProfile profile = new LendingTermProfile();
        profile.setLendingProduct(product);
        profile.setMinAmount(dto.getMinAmount());
        profile.setMaxAmount(dto.getMaxAmount());
        profile.setMinTermMonths(dto.getMinTermMonths());
        profile.setMaxTermMonths(dto.getMaxTermMonths());
        profile.setRepaymentFrequency(dto.getRepaymentFrequency());
        
        LendingTermProfile saved = termProfileRepository.save(profile);
        return convertToTermProfileDTO(saved);
    }
    
    public List<LendingTermProfileDTO> getTermProfiles(Long productId) {
        return termProfileRepository.findByLendingProductId(productId).stream()
            .map(this::convertToTermProfileDTO)
            .collect(Collectors.toList());
    }
    
    public LendingTermProfileDTO updateTermProfile(Long profileId, LendingTermProfileDTO dto) {
        LendingTermProfile profile = termProfileRepository.findById(profileId)
            .orElseThrow(() -> new RuntimeException("Term profile not found with id: " + profileId));
        
        profile.setMinAmount(dto.getMinAmount());
        profile.setMaxAmount(dto.getMaxAmount());
        profile.setMinTermMonths(dto.getMinTermMonths());
        profile.setMaxTermMonths(dto.getMaxTermMonths());
        profile.setRepaymentFrequency(dto.getRepaymentFrequency());
        
        LendingTermProfile updated = termProfileRepository.save(profile);
        return convertToTermProfileDTO(updated);
    }
    
    public void deleteTermProfile(Long profileId) {
        termProfileRepository.deleteById(profileId);
    }
    
    // ==================== Rate Matrix Management ====================
    
    @CacheEvict(value = "lendingRates", allEntries = true)
    public LendingRateMatrixDTO addRate(Long productId, LendingRateMatrixDTO dto) {
        LendingProduct product = lendingProductRepository.findById(productId)
            .orElseThrow(() -> new RuntimeException("Lending product not found with id: " + productId));
        
        LendingRateMatrix rate = new LendingRateMatrix();
        rate.setLendingProduct(product);
        rate.setCustomerType(dto.getCustomerType());
        rate.setTermFromMonths(dto.getTermFromMonths());
        rate.setTermToMonths(dto.getTermToMonths());
        rate.setInterestRate(dto.getInterestRate());
        rate.setEffectiveFrom(dto.getEffectiveFrom() != null ? dto.getEffectiveFrom() : LocalDate.now());
        rate.setEffectiveTo(dto.getEffectiveTo());
        
        LendingRateMatrix saved = rateMatrixRepository.save(rate);
        
        // Create audit log
        LendingAuditLog auditLog = new LendingAuditLog(product, "system",
            "Rate added for " + dto.getCustomerType() + ": " + dto.getInterestRate() + "%", 
            AuditAction.RATE_UPDATE);
        auditLogRepository.save(auditLog);
        
        return convertToRateMatrixDTO(saved);
    }
    
    @Cacheable(value = "lendingRates", key = "#productId + '_' + (#customerType != null ? #customerType : 'all')")
    public List<LendingRateMatrixDTO> getRates(Long productId, String customerType) {
        List<LendingRateMatrix> rates;
        if (customerType != null && !customerType.isEmpty()) {
            rates = rateMatrixRepository.findByLendingProductIdAndCustomerType(
                productId, CustomerType.valueOf(customerType));
        } else {
            rates = rateMatrixRepository.findByLendingProductId(productId);
        }
        return rates.stream()
            .map(this::convertToRateMatrixDTO)
            .collect(Collectors.toList());
    }
    
    @CacheEvict(value = "lendingRates", allEntries = true)
    public LendingRateMatrixDTO updateRate(Long rateId, LendingRateMatrixDTO dto) {
        LendingRateMatrix rate = rateMatrixRepository.findById(rateId)
            .orElseThrow(() -> new RuntimeException("Rate not found with id: " + rateId));
        
        rate.setCustomerType(dto.getCustomerType());
        rate.setTermFromMonths(dto.getTermFromMonths());
        rate.setTermToMonths(dto.getTermToMonths());
        rate.setInterestRate(dto.getInterestRate());
        rate.setEffectiveFrom(dto.getEffectiveFrom());
        rate.setEffectiveTo(dto.getEffectiveTo());
        
        LendingRateMatrix updated = rateMatrixRepository.save(rate);
        return convertToRateMatrixDTO(updated);
    }
    
    @CacheEvict(value = "lendingRates", allEntries = true)
    public void deleteRate(Long rateId) {
        rateMatrixRepository.deleteById(rateId);
    }
    
    // ==================== Business Rule Management ====================
    
    public LendingBusinessRuleDTO addRule(Long productId, LendingBusinessRuleDTO dto) {
        LendingProduct product = lendingProductRepository.findById(productId)
            .orElseThrow(() -> new RuntimeException("Lending product not found with id: " + productId));
        
        BusinessRuleType ruleType = ruleTypeRepository.findById(dto.getRuleTypeId())
            .orElseThrow(() -> new RuntimeException("Rule type not found with id: " + dto.getRuleTypeId()));
        
        LendingBusinessRule rule = new LendingBusinessRule();
        rule.setLendingProduct(product);
        rule.setRuleType(ruleType);
        rule.setRuleValue(dto.getRuleValue());
        rule.setEffectiveFrom(dto.getEffectiveFrom() != null ? dto.getEffectiveFrom() : LocalDate.now());
        rule.setEffectiveTo(dto.getEffectiveTo());
        
        LendingBusinessRule saved = businessRuleRepository.save(rule);
        
        // Create audit log
        LendingAuditLog auditLog = new LendingAuditLog(product, "system",
            "Business rule added: " + ruleType.getName(), AuditAction.RULE_UPDATE);
        auditLogRepository.save(auditLog);
        
        return convertToBusinessRuleDTO(saved);
    }
    
    public List<LendingBusinessRuleDTO> getRules(Long productId) {
        return businessRuleRepository.findByLendingProductId(productId).stream()
            .map(this::convertToBusinessRuleDTO)
            .collect(Collectors.toList());
    }
    
    public LendingBusinessRuleDTO updateRule(Long ruleId, LendingBusinessRuleDTO dto) {
        LendingBusinessRule rule = businessRuleRepository.findById(ruleId)
            .orElseThrow(() -> new RuntimeException("Rule not found with id: " + ruleId));
        
        if (dto.getRuleTypeId() != null) {
            BusinessRuleType ruleType = ruleTypeRepository.findById(dto.getRuleTypeId())
                .orElseThrow(() -> new RuntimeException("Rule type not found"));
            rule.setRuleType(ruleType);
        }
        
        rule.setRuleValue(dto.getRuleValue());
        rule.setEffectiveFrom(dto.getEffectiveFrom());
        rule.setEffectiveTo(dto.getEffectiveTo());
        
        LendingBusinessRule updated = businessRuleRepository.save(rule);
        return convertToBusinessRuleDTO(updated);
    }
    
    public void deleteRule(Long ruleId) {
        businessRuleRepository.deleteById(ruleId);
    }
    
    // ==================== Batch Processing ====================
    
    @Caching(evict = {
        @CacheEvict(value = "lendingProducts", allEntries = true),
        @CacheEvict(value = "lendingProductDetails", allEntries = true)
    })
    public List<LendingProduct> batchCreateProducts(List<LendingProduct> products, String createdBy) {
        List<LendingProduct> savedProducts = lendingProductRepository.saveAll(products);
        
        // Create audit logs for all products
        List<LendingAuditLog> auditLogs = savedProducts.stream()
            .map(p -> new LendingAuditLog(p, createdBy, 
                "Batch created: " + p.getProductName(), AuditAction.CREATE))
            .collect(Collectors.toList());
        auditLogRepository.saveAll(auditLogs);
        
        return savedProducts;
    }
    
    @Caching(evict = {
        @CacheEvict(value = "lendingProducts", allEntries = true),
        @CacheEvict(value = "lendingProductDetails", allEntries = true)
    })
    public void batchDeleteProducts(List<Long> productIds, String deletedBy) {
        List<LendingProduct> products = lendingProductRepository.findAllById(productIds);
        
        // Create audit logs before deletion
        List<LendingAuditLog> auditLogs = products.stream()
            .map(p -> new LendingAuditLog(p, deletedBy,
                "Batch deleted: " + p.getProductName(), AuditAction.DELETE))
            .collect(Collectors.toList());
        auditLogRepository.saveAll(auditLogs);
        
        lendingProductRepository.deleteAllById(productIds);
    }
    
    @CacheEvict(value = "lendingRates", allEntries = true)
    public List<LendingRateMatrix> batchUpdateRates(List<LendingRateMatrix> rates) {
        return rateMatrixRepository.saveAll(rates);
    }
    
    // ==================== Conversion Methods ====================
    
    private LendingProductSummaryDTO convertToSummaryDTO(LendingProduct product) {
        return new LendingProductSummaryDTO(
            product.getId(),
            product.getProductCode(),
            product.getProductName(),
            product.getDescription(),
            product.getStatus(),
            product.getCurrency(),
            product.getLoanType()
        );
    }
    
    private LendingProductDetailsDTO convertToDetailsDTO(LendingProduct product) {
        LendingProductDetailsDTO dto = new LendingProductDetailsDTO();
        dto.setId(product.getId());
        dto.setProductCode(product.getProductCode());
        dto.setProductName(product.getProductName());
        dto.setDescription(product.getDescription());
        dto.setStatus(product.getStatus());
        dto.setCurrency(product.getCurrency());
        dto.setMinLoanAmount(product.getMinLoanAmount());
        dto.setMaxLoanAmount(product.getMaxLoanAmount());
        dto.setMinTenureMonths(product.getMinTenureMonths());
        dto.setMaxTenureMonths(product.getMaxTenureMonths());
        dto.setInterestRate(product.getInterestRate());
        dto.setLoanType(product.getLoanType());
        dto.setProcessingFeePercentage(product.getProcessingFeePercentage());
        dto.setPrepaymentAllowed(product.getPrepaymentAllowed());
        dto.setPrepaymentPenaltyPercentage(product.getPrepaymentPenaltyPercentage());
        
        // Load related data
        dto.setTermProfiles(getTermProfiles(product.getId()));
        dto.setRateMatrices(getRates(product.getId(), null));
        dto.setBusinessRules(getRules(product.getId()));
        
        return dto;
    }
    
    private LendingTermProfileDTO convertToTermProfileDTO(LendingTermProfile profile) {
        LendingTermProfileDTO dto = new LendingTermProfileDTO();
        dto.setId(profile.getId());
        dto.setLendingProductId(profile.getLendingProduct().getId());
        dto.setMinAmount(profile.getMinAmount());
        dto.setMaxAmount(profile.getMaxAmount());
        dto.setMinTermMonths(profile.getMinTermMonths());
        dto.setMaxTermMonths(profile.getMaxTermMonths());
        dto.setRepaymentFrequency(profile.getRepaymentFrequency());
        return dto;
    }
    
    private LendingRateMatrixDTO convertToRateMatrixDTO(LendingRateMatrix rate) {
        LendingRateMatrixDTO dto = new LendingRateMatrixDTO();
        dto.setId(rate.getId());
        dto.setLendingProductId(rate.getLendingProduct().getId());
        dto.setCustomerType(rate.getCustomerType());
        dto.setTermFromMonths(rate.getTermFromMonths());
        dto.setTermToMonths(rate.getTermToMonths());
        dto.setInterestRate(rate.getInterestRate());
        dto.setEffectiveFrom(rate.getEffectiveFrom());
        dto.setEffectiveTo(rate.getEffectiveTo());
        return dto;
    }
    
    private LendingBusinessRuleDTO convertToBusinessRuleDTO(LendingBusinessRule rule) {
        LendingBusinessRuleDTO dto = new LendingBusinessRuleDTO();
        dto.setId(rule.getId());
        dto.setLendingProductId(rule.getLendingProduct().getId());
        dto.setRuleTypeId(rule.getRuleType().getId());
        dto.setRuleTypeName(rule.getRuleType().getName());
        dto.setRuleTypeCode(rule.getRuleType().getCode());
        dto.setRuleValue(rule.getRuleValue());
        dto.setEffectiveFrom(rule.getEffectiveFrom());
        dto.setEffectiveTo(rule.getEffectiveTo());
        return dto;
    }
}
