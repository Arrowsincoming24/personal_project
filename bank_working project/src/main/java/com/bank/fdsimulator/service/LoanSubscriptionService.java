package com.bank.fdsimulator.service;

import com.bank.fdsimulator.dto.LoanCalculationRequest;
import com.bank.fdsimulator.dto.LoanCalculationResponse;
import com.bank.fdsimulator.dto.LoanSubscriptionRequest;
import com.bank.fdsimulator.entity.*;
import com.bank.fdsimulator.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class LoanSubscriptionService {
    
    @Autowired
    private LoanSubscriptionRepository loanSubscriptionRepository;
    
    @Autowired
    private LendingProductRepository lendingProductRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private LoanCalculatorService calculatorService;
    
    @Autowired
    private LendingAuditLogRepository auditLogRepository;
    
    public LoanSubscription subscribeLoan(Long userId, LoanSubscriptionRequest request) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        
        LendingProduct product = lendingProductRepository.findById(request.getLendingProductId())
            .orElseThrow(() -> new RuntimeException("Lending product not found"));
        
        // Validate loan amount and tenure
        if (request.getLoanAmount().compareTo(product.getMinLoanAmount()) < 0 ||
            request.getLoanAmount().compareTo(product.getMaxLoanAmount()) > 0) {
            throw new RuntimeException("Loan amount must be between " + 
                product.getMinLoanAmount() + " and " + product.getMaxLoanAmount());
        }
        
        if (request.getTenureMonths() < product.getMinTenureMonths() ||
            request.getTenureMonths() > product.getMaxTenureMonths()) {
            throw new RuntimeException("Tenure must be between " + 
                product.getMinTenureMonths() + " and " + product.getMaxTenureMonths() + " months");
        }
        
        // Calculate loan details
        LoanCalculationRequest calcRequest = new LoanCalculationRequest();
        calcRequest.setLoanAmount(request.getLoanAmount());
        calcRequest.setTenureMonths(request.getTenureMonths());
        calcRequest.setInterestRate(product.getInterestRate());
        
        LoanCalculationResponse calculation = calculatorService.calculateLoan(calcRequest);
        
        // Create subscription
        LoanSubscription subscription = new LoanSubscription();
        subscription.setUser(user);
        subscription.setLendingProduct(product);
        subscription.setLoanAmount(request.getLoanAmount());
        subscription.setTenureMonths(request.getTenureMonths());
        subscription.setInterestRate(product.getInterestRate());
        subscription.setMonthlyEmi(calculation.getMonthlyEmi());
        subscription.setTotalInterest(calculation.getTotalInterest());
        subscription.setTotalAmount(calculation.getTotalAmount());
        subscription.setProcessingFee(calculation.getProcessingFee());
        subscription.setCurrency(request.getCurrency() != null ? request.getCurrency() : "INR");
        subscription.setStatus(LoanSubscription.LoanStatus.PENDING);
        
        LoanSubscription saved = loanSubscriptionRepository.save(subscription);
        
        // Create audit log
        LendingAuditLog auditLog = new LendingAuditLog(product, user.getUsername(),
            "Loan subscription created for amount: " + request.getLoanAmount(), 
            LendingAuditLog.AuditAction.SUBSCRIPTION);
        auditLogRepository.save(auditLog);
        
        return saved;
    }
    
    public List<LoanSubscription> getUserLoans(Long userId) {
        return loanSubscriptionRepository.findByUserId(userId);
    }
    
    public LoanSubscription approveLoan(Long subscriptionId, String approvedBy) {
        LoanSubscription subscription = loanSubscriptionRepository.findById(subscriptionId)
            .orElseThrow(() -> new RuntimeException("Loan subscription not found"));
        
        subscription.setStatus(LoanSubscription.LoanStatus.APPROVED);
        return loanSubscriptionRepository.save(subscription);
    }
    
    public LoanSubscription disburseLoan(Long subscriptionId, LocalDate disbursementDate) {
        LoanSubscription subscription = loanSubscriptionRepository.findById(subscriptionId)
            .orElseThrow(() -> new RuntimeException("Loan subscription not found"));
        
        subscription.setStatus(LoanSubscription.LoanStatus.DISBURSED);
        subscription.setDisbursementDate(disbursementDate);
        subscription.setMaturityDate(disbursementDate.plusMonths(subscription.getTenureMonths()));
        
        return loanSubscriptionRepository.save(subscription);
    }
    
    public LoanSubscription closeLoan(Long subscriptionId) {
        LoanSubscription subscription = loanSubscriptionRepository.findById(subscriptionId)
            .orElseThrow(() -> new RuntimeException("Loan subscription not found"));
        
        subscription.setStatus(LoanSubscription.LoanStatus.CLOSED);
        return loanSubscriptionRepository.save(subscription);
    }
    
    public List<LoanSubscription> getAllLoans() {
        return loanSubscriptionRepository.findAll();
    }
    
    public List<LoanSubscription> getLoansByStatus(LoanSubscription.LoanStatus status) {
        return loanSubscriptionRepository.findByStatus(status);
    }
}
