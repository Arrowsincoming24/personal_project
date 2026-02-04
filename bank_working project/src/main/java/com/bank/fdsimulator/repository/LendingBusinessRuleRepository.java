package com.bank.fdsimulator.repository;

import com.bank.fdsimulator.entity.LendingBusinessRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LendingBusinessRuleRepository extends JpaRepository<LendingBusinessRule, Long> {
    List<LendingBusinessRule> findByLendingProductId(Long lendingProductId);
}
