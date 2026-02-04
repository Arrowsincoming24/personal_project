package com.bank.fdsimulator.controller;

import com.bank.fdsimulator.dto.*;
import com.bank.fdsimulator.entity.LendingProduct;
import com.bank.fdsimulator.service.LendingManagementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lending")
@Tag(name = "Lending Product Management", description = "APIs for managing lending products")
public class LendingProductController {
    
    @Autowired
    private LendingManagementService lendingManagementService;
    
    @GetMapping("/products")
    @Operation(summary = "Get all lending products")
    public ResponseEntity<List<LendingProductSummaryDTO>> getAllProducts() {
        return ResponseEntity.ok(lendingManagementService.getAllProducts());
    }
    
    @GetMapping("/products/active")
    @Operation(summary = "Get active lending products")
    public ResponseEntity<List<LendingProductSummaryDTO>> getActiveProducts() {
        return ResponseEntity.ok(lendingManagementService.getActiveProducts());
    }
    
    @GetMapping("/products/{id}")
    @Operation(summary = "Get lending product details")
    public ResponseEntity<LendingProductDetailsDTO> getProductDetails(@PathVariable Long id) {
        return ResponseEntity.ok(lendingManagementService.getProductDetails(id));
    }
    
    @PostMapping("/products")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create new lending product")
    public ResponseEntity<LendingProduct> createProduct(@RequestBody LendingProduct product) {
        return ResponseEntity.ok(lendingManagementService.createProduct(product, "admin"));
    }
    
    @PutMapping("/products/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update lending product")
    public ResponseEntity<LendingProduct> updateProduct(@PathVariable Long id, @RequestBody LendingProduct product) {
        return ResponseEntity.ok(lendingManagementService.updateProduct(id, product, "admin"));
    }
    
    @DeleteMapping("/products/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete lending product")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        lendingManagementService.deleteProduct(id, "admin");
        return ResponseEntity.ok().build();
    }
    
    @PutMapping("/products/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Change product status")
    public ResponseEntity<LendingProduct> changeStatus(@PathVariable Long id, 
                                                       @RequestParam LendingProduct.ProductStatus status) {
        return ResponseEntity.ok(lendingManagementService.changeStatus(id, status, "admin"));
    }
    
    // Term Profile Management
    @PostMapping("/products/{productId}/term-profiles")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Add term profile to lending product")
    public ResponseEntity<LendingTermProfileDTO> addTermProfile(@PathVariable Long productId, 
                                                                @RequestBody LendingTermProfileDTO dto) {
        return ResponseEntity.ok(lendingManagementService.addTermProfile(productId, dto));
    }
    
    @GetMapping("/products/{productId}/term-profiles")
    @Operation(summary = "Get term profiles for lending product")
    public ResponseEntity<List<LendingTermProfileDTO>> getTermProfiles(@PathVariable Long productId) {
        return ResponseEntity.ok(lendingManagementService.getTermProfiles(productId));
    }
    
    @PutMapping("/term-profiles/{profileId}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update term profile")
    public ResponseEntity<LendingTermProfileDTO> updateTermProfile(@PathVariable Long profileId, 
                                                                   @RequestBody LendingTermProfileDTO dto) {
        return ResponseEntity.ok(lendingManagementService.updateTermProfile(profileId, dto));
    }
    
    @DeleteMapping("/term-profiles/{profileId}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete term profile")
    public ResponseEntity<Void> deleteTermProfile(@PathVariable Long profileId) {
        lendingManagementService.deleteTermProfile(profileId);
        return ResponseEntity.ok().build();
    }
    
    // Rate Matrix Management
    @PostMapping("/products/{productId}/rates")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Add rate to lending product")
    public ResponseEntity<LendingRateMatrixDTO> addRate(@PathVariable Long productId, 
                                                        @RequestBody LendingRateMatrixDTO dto) {
        return ResponseEntity.ok(lendingManagementService.addRate(productId, dto));
    }
    
    @GetMapping("/products/{productId}/rates")
    @Operation(summary = "Get rates for lending product")
    public ResponseEntity<List<LendingRateMatrixDTO>> getRates(@PathVariable Long productId,
                                                               @RequestParam(required = false) String customerType) {
        return ResponseEntity.ok(lendingManagementService.getRates(productId, customerType));
    }
    
    @PutMapping("/rates/{rateId}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update rate")
    public ResponseEntity<LendingRateMatrixDTO> updateRate(@PathVariable Long rateId, 
                                                           @RequestBody LendingRateMatrixDTO dto) {
        return ResponseEntity.ok(lendingManagementService.updateRate(rateId, dto));
    }
    
    @DeleteMapping("/rates/{rateId}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete rate")
    public ResponseEntity<Void> deleteRate(@PathVariable Long rateId) {
        lendingManagementService.deleteRate(rateId);
        return ResponseEntity.ok().build();
    }
    
    // Business Rule Management
    @PostMapping("/products/{productId}/rules")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Add business rule to lending product")
    public ResponseEntity<LendingBusinessRuleDTO> addRule(@PathVariable Long productId, 
                                                          @RequestBody LendingBusinessRuleDTO dto) {
        return ResponseEntity.ok(lendingManagementService.addRule(productId, dto));
    }
    
    @GetMapping("/products/{productId}/rules")
    @Operation(summary = "Get business rules for lending product")
    public ResponseEntity<List<LendingBusinessRuleDTO>> getRules(@PathVariable Long productId) {
        return ResponseEntity.ok(lendingManagementService.getRules(productId));
    }
    
    @PutMapping("/rules/{ruleId}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update business rule")
    public ResponseEntity<LendingBusinessRuleDTO> updateRule(@PathVariable Long ruleId, 
                                                             @RequestBody LendingBusinessRuleDTO dto) {
        return ResponseEntity.ok(lendingManagementService.updateRule(ruleId, dto));
    }
    
    @DeleteMapping("/rules/{ruleId}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete business rule")
    public ResponseEntity<Void> deleteRule(@PathVariable Long ruleId) {
        lendingManagementService.deleteRule(ruleId);
        return ResponseEntity.ok().build();
    }
    
    // Batch Processing
    @PostMapping("/products/batch")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Batch create lending products")
    public ResponseEntity<List<LendingProduct>> batchCreateProducts(@RequestBody List<LendingProduct> products) {
        return ResponseEntity.ok(lendingManagementService.batchCreateProducts(products, "admin"));
    }
    
    @DeleteMapping("/products/batch")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Batch delete lending products")
    public ResponseEntity<Void> batchDeleteProducts(@RequestBody List<Long> productIds) {
        lendingManagementService.batchDeleteProducts(productIds, "admin");
        return ResponseEntity.ok().build();
    }
}
