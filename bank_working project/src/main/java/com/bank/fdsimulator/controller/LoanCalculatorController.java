package com.bank.fdsimulator.controller;

import com.bank.fdsimulator.dto.LoanCalculationRequest;
import com.bank.fdsimulator.dto.LoanCalculationResponse;
import com.bank.fdsimulator.service.LoanCalculatorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/lending/calculator")
@Tag(name = "Loan Calculator", description = "APIs for loan calculations")
public class LoanCalculatorController {
    
    @Autowired
    private LoanCalculatorService calculatorService;
    
    @PostMapping("/calculate")
    @Operation(summary = "Calculate loan EMI and schedule")
    public ResponseEntity<LoanCalculationResponse> calculateLoan(@RequestBody LoanCalculationRequest request) {
        return ResponseEntity.ok(calculatorService.calculateLoan(request));
    }
    
    @GetMapping("/loan-from-emi")
    @Operation(summary = "Calculate loan amount from desired EMI")
    public ResponseEntity<BigDecimal> calculateLoanFromEmi(
            @RequestParam BigDecimal desiredEmi,
            @RequestParam BigDecimal interestRate,
            @RequestParam Integer tenureMonths) {
        BigDecimal loanAmount = calculatorService.calculateLoanAmountFromEmi(desiredEmi, interestRate, tenureMonths);
        return ResponseEntity.ok(loanAmount);
    }
    
    @PostMapping("/prepayment-impact")
    @Operation(summary = "Calculate prepayment impact on loan")
    public ResponseEntity<LoanCalculationResponse> calculatePrepaymentImpact(
            @RequestParam BigDecimal principal,
            @RequestParam BigDecimal interestRate,
            @RequestParam Integer tenureMonths,
            @RequestParam BigDecimal prepaymentAmount,
            @RequestParam Integer prepaymentMonth) {
        LoanCalculationResponse response = calculatorService.calculatePrepaymentImpact(
            principal, interestRate, tenureMonths, prepaymentAmount, prepaymentMonth);
        return ResponseEntity.ok(response);
    }
}
