package com.bank.fdsimulator.repository;

import com.bank.fdsimulator.entity.LoanSubscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanSubscriptionRepository extends JpaRepository<LoanSubscription, Long> {
    List<LoanSubscription> findByUserId(Long userId);
    List<LoanSubscription> findByLendingProductId(Long lendingProductId);
    List<LoanSubscription> findByStatus(LoanSubscription.LoanStatus status);
}
