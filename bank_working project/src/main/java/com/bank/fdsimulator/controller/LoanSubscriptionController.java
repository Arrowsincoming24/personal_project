package com.bank.fdsimulator.controller;

import com.bank.fdsimulator.dto.LoanSubscriptionRequest;
import com.bank.fdsimulator.entity.LoanSubscription;
import com.bank.fdsimulator.service.LoanSubscriptionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/lending/subscriptions")
@Tag(name = "Loan Subscriptions", description = "APIs for managing loan subscriptions")
public class LoanSubscriptionController {
    
    @Autowired
    private LoanSubscriptionService subscriptionService;
    
    @PostMapping
    @PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
    @Operation(summary = "Subscribe to a loan product")
    public ResponseEntity<LoanSubscription> subscribeLoan(@RequestParam Long userId, 
                                                          @RequestBody LoanSubscriptionRequest request) {
        return ResponseEntity.ok(subscriptionService.subscribeLoan(userId, request));
    }
    
    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
    @Operation(summary = "Get user's loan subscriptions")
    public ResponseEntity<List<LoanSubscription>> getUserLoans(@PathVariable Long userId) {
        return ResponseEntity.ok(subscriptionService.getUserLoans(userId));
    }
    
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get all loan subscriptions")
    public ResponseEntity<List<LoanSubscription>> getAllLoans() {
        return ResponseEntity.ok(subscriptionService.getAllLoans());
    }
    
    @GetMapping("/status/{status}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get loans by status")
    public ResponseEntity<List<LoanSubscription>> getLoansByStatus(@PathVariable LoanSubscription.LoanStatus status) {
        return ResponseEntity.ok(subscriptionService.getLoansByStatus(status));
    }
    
    @PutMapping("/{subscriptionId}/approve")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Approve loan subscription")
    public ResponseEntity<LoanSubscription> approveLoan(@PathVariable Long subscriptionId,
                                                       @RequestParam String approvedBy) {
        return ResponseEntity.ok(subscriptionService.approveLoan(subscriptionId, approvedBy));
    }
    
    @PutMapping("/{subscriptionId}/disburse")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Disburse loan")
    public ResponseEntity<LoanSubscription> disburseLoan(@PathVariable Long subscriptionId,
                                                        @RequestParam LocalDate disbursementDate) {
        return ResponseEntity.ok(subscriptionService.disburseLoan(subscriptionId, disbursementDate));
    }
    
    @PutMapping("/{subscriptionId}/close")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Close loan")
    public ResponseEntity<LoanSubscription> closeLoan(@PathVariable Long subscriptionId) {
        return ResponseEntity.ok(subscriptionService.closeLoan(subscriptionId));
    }
}
