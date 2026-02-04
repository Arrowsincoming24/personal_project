package com.bank.fdsimulator.repository;

import com.bank.fdsimulator.model.InsuranceProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InsuranceProductRepository extends JpaRepository<InsuranceProduct, Long> {
    
    List<InsuranceProduct> findByType(String type);
    
    List<InsuranceProduct> findByStatus(String status);
    
    List<InsuranceProduct> findByTypeAndStatus(String type, String status);
    
    long countByType(String type);
    
    List<InsuranceProduct> findByProductNameContainingIgnoreCase(String productName);
}
