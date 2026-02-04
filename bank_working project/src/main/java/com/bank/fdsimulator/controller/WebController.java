package com.bank.fdsimulator.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {
    
    @GetMapping("/")
    public String home() {
        return "redirect:cashcached";
    }
    
    @GetMapping("/login")
    public String login() {
        return "emerald-login";
    }
    
    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "emerald-admin-dashboard";
    }
    
    @GetMapping("/admin/dashboard-v2")
    public String adminDashboardV2() {
        return "emerald-admin-dashboard";
    }
    
    @GetMapping("/admin/dashboard-old")
    public String adminDashboardOld() {
        return "admin-dashboard-new";
    }
    
    @GetMapping("/admin/products")
    public String adminProducts() {
        return "admin-product-management";
    }
    
    @GetMapping("/admin/users")
    public String adminUsers() {
        return "admin-user-management-v2";
    }
    
    @GetMapping("/admin/time-travel")
    public String adminTimeTravel() {
        return "admin-time-travel";
    }
    
    @GetMapping("/admin/batch-processing")
    public String adminBatchProcessing() {
        return "admin-batch-processing";
    }
    
    @GetMapping("/admin/analytics")
    public String adminAnalytics() {
        return "admin-analytics";
    }
    
    @GetMapping("/admin/reports")
    public String adminReports() {
        return "admin-reports";
    }
    
    @GetMapping("/admin/fixed-deposits")
    public String adminFixedDeposits() {
        return "admin-modern";
    }
    
    @GetMapping("/customer/dashboard")
    public String customerDashboard() {
        return "customer-modern";
    }
    
    @GetMapping("/customer/dashboard-old")
    public String customerDashboardOld() {
        return "customer-dashboard";
    }
    
    @GetMapping("/register")
    public String register() {
        return "emerald-register";
    }
    
    @GetMapping("/cashcached")
    public String cashcached() {
        return "emerald-home-v2";
    }
    
    @GetMapping("/about")
    public String about() {
        return "emerald-about";
    }
    
    @GetMapping("/corporate/dashboard")
    public String corporateDashboard() {
        return "corporate-dashboard";
    }
    
    @GetMapping("/fd-calculator")
    public String fdCalculator() {
        return "fd-calculator-premium";
    }
    
    // Lending Module Routes
    @GetMapping("/customer/lending")
    public String customerLending() {
        return "customer-lending-dashboard";
    }
    
    @GetMapping("/loan-calculator")
    public String loanCalculator() {
        return "loan-calculator";
    }
    
    // Separate Admin Module Routes
    @GetMapping("/admin/deposits")
    public String adminDeposits() {
        return "admin-deposits";
    }
    
    @GetMapping("/admin/lending")
    public String adminLending() {
        return "admin-lending";
    }
    
    @GetMapping("/admin/mutual-funds")
    public String adminMutualFunds() {
        return "admin-mutual-funds";
    }
    
    @GetMapping("/admin/insurance")
    public String adminInsurance() {
        return "admin-insurance";
    }
    
    // Customer Module Routes
    @GetMapping("/mutual-funds")
    public String customerMutualFunds() {
        return "customer-mutual-funds";
    }
    
    @GetMapping("/insurance")
    public String customerInsurance() {
        return "customer-insurance";
    }
}
