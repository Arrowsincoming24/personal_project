package com.bank.fdsimulator.repository;

import com.bank.fdsimulator.entity.LendingAuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LendingAuditLogRepository extends JpaRepository<LendingAuditLog, Long> {
    List<LendingAuditLog> findByLendingProductId(Long lendingProductId);
    List<LendingAuditLog> findByActionBy(String actionBy);
}
