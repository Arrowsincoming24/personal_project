package com.bank.fdsimulator.service;

import com.bank.fdsimulator.dto.LoanCalculationRequest;
import com.bank.fdsimulator.dto.LoanCalculationResponse;
import com.bank.fdsimulator.dto.LoanCalculationResponse.EmiScheduleItem;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Service
public class LoanCalculatorService {
    
    /**
     * Calculate EMI using the formula:
     * EMI = [P x R x (1+R)^N] / [(1+R)^N-1]
     * where P = Principal loan amount
     *       R = Monthly interest rate (annual rate / 12 / 100)
     *       N = Number of monthly installments
     */
    public LoanCalculationResponse calculateLoan(LoanCalculationRequest request) {
        BigDecimal principal = request.getLoanAmount();
        Integer tenureMonths = request.getTenureMonths();
        BigDecimal annualRate = request.getInterestRate();
        
        // Calculate monthly interest rate
        BigDecimal monthlyRate = annualRate
            .divide(BigDecimal.valueOf(12), 10, RoundingMode.HALF_UP)
            .divide(BigDecimal.valueOf(100), 10, RoundingMode.HALF_UP);
        
        // Calculate EMI
        BigDecimal emi = calculateEMI(principal, monthlyRate, tenureMonths);
        
        // Calculate total amount and interest
        BigDecimal totalAmount = emi.multiply(BigDecimal.valueOf(tenureMonths));
        BigDecimal totalInterest = totalAmount.subtract(principal);
        
        // Calculate processing fee (typically 1-2% of loan amount)
        BigDecimal processingFee = principal.multiply(BigDecimal.valueOf(0.01))
            .setScale(2, RoundingMode.HALF_UP);
        
        // Generate EMI schedule
        List<EmiScheduleItem> emiSchedule = generateEmiSchedule(principal, monthlyRate, emi, tenureMonths);
        
        // Build response
        LoanCalculationResponse response = new LoanCalculationResponse();
        response.setLoanAmount(principal);
        response.setTenureMonths(tenureMonths);
        response.setInterestRate(annualRate);
        response.setMonthlyEmi(emi.setScale(2, RoundingMode.HALF_UP));
        response.setTotalInterest(totalInterest.setScale(2, RoundingMode.HALF_UP));
        response.setTotalAmount(totalAmount.setScale(2, RoundingMode.HALF_UP));
        response.setProcessingFee(processingFee);
        response.setEmiSchedule(emiSchedule);
        
        return response;
    }
    
    private BigDecimal calculateEMI(BigDecimal principal, BigDecimal monthlyRate, Integer tenureMonths) {
        if (monthlyRate.compareTo(BigDecimal.ZERO) == 0) {
            // If interest rate is 0, EMI is simply principal divided by tenure
            return principal.divide(BigDecimal.valueOf(tenureMonths), 2, RoundingMode.HALF_UP);
        }
        
        // Calculate (1 + R)^N
        BigDecimal onePlusR = BigDecimal.ONE.add(monthlyRate);
        BigDecimal onePlusRPowerN = onePlusR.pow(tenureMonths);
        
        // Calculate numerator: P x R x (1+R)^N
        BigDecimal numerator = principal
            .multiply(monthlyRate)
            .multiply(onePlusRPowerN);
        
        // Calculate denominator: (1+R)^N - 1
        BigDecimal denominator = onePlusRPowerN.subtract(BigDecimal.ONE);
        
        // Calculate EMI
        return numerator.divide(denominator, 2, RoundingMode.HALF_UP);
    }
    
    private List<EmiScheduleItem> generateEmiSchedule(BigDecimal principal, BigDecimal monthlyRate, 
                                                      BigDecimal emi, Integer tenureMonths) {
        List<EmiScheduleItem> schedule = new ArrayList<>();
        BigDecimal outstandingBalance = principal;
        
        for (int month = 1; month <= tenureMonths; month++) {
            // Calculate interest component for this month
            BigDecimal interestComponent = outstandingBalance
                .multiply(monthlyRate)
                .setScale(2, RoundingMode.HALF_UP);
            
            // Calculate principal component
            BigDecimal principalComponent = emi.subtract(interestComponent);
            
            // For the last month, adjust to ensure outstanding balance becomes zero
            if (month == tenureMonths) {
                principalComponent = outstandingBalance;
                BigDecimal adjustedEmi = principalComponent.add(interestComponent);
                outstandingBalance = BigDecimal.ZERO;
                
                EmiScheduleItem item = new EmiScheduleItem(
                    month,
                    adjustedEmi.setScale(2, RoundingMode.HALF_UP),
                    principalComponent.setScale(2, RoundingMode.HALF_UP),
                    interestComponent,
                    outstandingBalance
                );
                schedule.add(item);
            } else {
                // Update outstanding balance
                outstandingBalance = outstandingBalance.subtract(principalComponent);
                
                EmiScheduleItem item = new EmiScheduleItem(
                    month,
                    emi,
                    principalComponent.setScale(2, RoundingMode.HALF_UP),
                    interestComponent,
                    outstandingBalance.setScale(2, RoundingMode.HALF_UP)
                );
                schedule.add(item);
            }
        }
        
        return schedule;
    }
    
    /**
     * Calculate loan amount based on desired EMI
     */
    public BigDecimal calculateLoanAmountFromEmi(BigDecimal desiredEmi, BigDecimal annualRate, Integer tenureMonths) {
        BigDecimal monthlyRate = annualRate
            .divide(BigDecimal.valueOf(12), 10, RoundingMode.HALF_UP)
            .divide(BigDecimal.valueOf(100), 10, RoundingMode.HALF_UP);
        
        if (monthlyRate.compareTo(BigDecimal.ZERO) == 0) {
            return desiredEmi.multiply(BigDecimal.valueOf(tenureMonths));
        }
        
        // Calculate (1 + R)^N
        BigDecimal onePlusR = BigDecimal.ONE.add(monthlyRate);
        BigDecimal onePlusRPowerN = onePlusR.pow(tenureMonths);
        
        // Calculate denominator: R x (1+R)^N
        BigDecimal denominator = monthlyRate.multiply(onePlusRPowerN);
        
        // Calculate numerator: (1+R)^N - 1
        BigDecimal numerator = onePlusRPowerN.subtract(BigDecimal.ONE);
        
        // Calculate principal: EMI x [(1+R)^N - 1] / [R x (1+R)^N]
        return desiredEmi.multiply(numerator).divide(denominator, 2, RoundingMode.HALF_UP);
    }
    
    /**
     * Calculate prepayment impact
     */
    public LoanCalculationResponse calculatePrepaymentImpact(BigDecimal principal, BigDecimal annualRate,
                                                             Integer tenureMonths, BigDecimal prepaymentAmount,
                                                             Integer prepaymentMonth) {
        // Calculate original loan
        LoanCalculationResponse originalLoan = calculateLoan(
            createRequest(principal, tenureMonths, annualRate)
        );
        
        // Calculate remaining principal after prepayment month
        BigDecimal remainingPrincipal = principal;
        BigDecimal monthlyRate = annualRate
            .divide(BigDecimal.valueOf(12), 10, RoundingMode.HALF_UP)
            .divide(BigDecimal.valueOf(100), 10, RoundingMode.HALF_UP);
        
        for (int i = 1; i <= prepaymentMonth; i++) {
            BigDecimal interestComponent = remainingPrincipal.multiply(monthlyRate);
            BigDecimal principalComponent = originalLoan.getMonthlyEmi().subtract(interestComponent);
            remainingPrincipal = remainingPrincipal.subtract(principalComponent);
        }
        
        // Apply prepayment
        remainingPrincipal = remainingPrincipal.subtract(prepaymentAmount);
        
        // Calculate new loan with reduced principal
        Integer remainingTenure = tenureMonths - prepaymentMonth;
        return calculateLoan(createRequest(remainingPrincipal, remainingTenure, annualRate));
    }
    
    private LoanCalculationRequest createRequest(BigDecimal amount, Integer tenure, BigDecimal rate) {
        LoanCalculationRequest request = new LoanCalculationRequest();
        request.setLoanAmount(amount);
        request.setTenureMonths(tenure);
        request.setInterestRate(rate);
        return request;
    }
}
