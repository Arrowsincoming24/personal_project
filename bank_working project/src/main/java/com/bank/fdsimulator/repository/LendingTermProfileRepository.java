package com.bank.fdsimulator.repository;

import com.bank.fdsimulator.entity.LendingTermProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LendingTermProfileRepository extends JpaRepository<LendingTermProfile, Long> {
    List<LendingTermProfile> findByLendingProductId(Long lendingProductId);
}
