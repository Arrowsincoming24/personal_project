package com.bank.fdsimulator.controller;

import com.bank.fdsimulator.model.InsuranceProduct;
import com.bank.fdsimulator.service.InsuranceProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin/insurance")
@CrossOrigin(origins = "*")
public class AdminInsuranceController {
    
    @Autowired
    private InsuranceProductService insuranceProductService;
    
    @GetMapping("/products")
    public ResponseEntity<List<InsuranceProduct>> getAllInsuranceProducts() {
        List<InsuranceProduct> products = insuranceProductService.getAllProducts();
        return ResponseEntity.ok(products);
    }
    
    @GetMapping("/products/{id}")
    public ResponseEntity<InsuranceProduct> getInsuranceProductById(@PathVariable Long id) {
        Optional<InsuranceProduct> product = insuranceProductService.getProductById(id);
        return product.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/products/type/{type}")
    public ResponseEntity<List<InsuranceProduct>> getProductsByType(@PathVariable String type) {
        List<InsuranceProduct> products = insuranceProductService.getProductsByType(type);
        return ResponseEntity.ok(products);
    }
    
    @PostMapping("/products")
    public ResponseEntity<InsuranceProduct> createInsuranceProduct(@RequestBody InsuranceProduct product) {
        InsuranceProduct createdProduct = insuranceProductService.createProduct(product);
        return ResponseEntity.ok(createdProduct);
    }
    
    @PutMapping("/products/{id}")
    public ResponseEntity<InsuranceProduct> updateInsuranceProduct(@PathVariable Long id, 
                                                                  @RequestBody InsuranceProduct product) {
        Optional<InsuranceProduct> updatedProduct = insuranceProductService.updateProduct(id, product);
        return updatedProduct.map(ResponseEntity::ok)
                             .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/products/{id}")
    public ResponseEntity<Void> deleteInsuranceProduct(@PathVariable Long id) {
        if (insuranceProductService.deleteProduct(id)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/products/active")
    public ResponseEntity<List<InsuranceProduct>> getActiveProducts() {
        List<InsuranceProduct> products = insuranceProductService.getActiveProducts();
        return ResponseEntity.ok(products);
    }
    
    @GetMapping("/stats")
    public ResponseEntity<?> getInsuranceStats() {
        var stats = insuranceProductService.getInsuranceStats();
        return ResponseEntity.ok(stats);
    }
}
