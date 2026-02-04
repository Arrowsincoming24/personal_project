package com.bank.fdsimulator.repository;

import com.bank.fdsimulator.entity.LendingRateMatrix;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LendingRateMatrixRepository extends JpaRepository<LendingRateMatrix, Long> {
    List<LendingRateMatrix> findByLendingProductId(Long lendingProductId);
    List<LendingRateMatrix> findByLendingProductIdAndCustomerType(Long lendingProductId, LendingRateMatrix.CustomerType customerType);
}
