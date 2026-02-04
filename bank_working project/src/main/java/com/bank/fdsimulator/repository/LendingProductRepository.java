package com.bank.fdsimulator.repository;

import com.bank.fdsimulator.entity.LendingProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LendingProductRepository extends JpaRepository<LendingProduct, Long> {
    List<LendingProduct> findByIsActive(Boolean isActive);
    List<LendingProduct> findByIsActiveTrue();
    List<LendingProduct> findByLoanType(LendingProduct.LoanType loanType);
}
