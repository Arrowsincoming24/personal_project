# STERLING INTERNATIONAL BANK - Complete Rebrand & Implementation Plan

## Bank Details
- **Name:** Sterling International Bank
- **Tagline:** "Nurturing Prosperity, Preserving Trust."
- **Established:** 2025
- **Headquarters:** Nariman Point, Mumbai, Maharashtra, India

## Color Scheme Update
### Old (EMERALD)
- Primary: #10b981 (Emerald Green)
- Secondary: #34d399
- Accent: #6ee7b7

### New (STERLING)
- **Primary:** #1e40af (Royal Blue)
- **Secondary:** #3b82f6 (Sky Blue)
- **Accent:** #d97706 (Amber/Gold)
- **Gradient:** Linear gradient from #1e40af to #3b82f6
- **Gold Accents:** #f59e0b for premium features
- **Background:** #000000 (Keep black)

## Implementation Checklist

### 1. Security & Routing ✅
- [x] Fix /about page routing
- [x] Add public routes for all calculator pages

### 2. Rebranding
- [ ] Update all "EMERALD" to "Sterling International"
- [ ] Update tagline everywhere
- [ ] Change logo icon from 💎 to 🏛️ or ⭐
- [ ] Update all color references

### 3. Admin Module Separation
- [ ] Create `/admin/deposits` - FD Product Management
- [ ] Create `/admin/lending` - Loan Product Management  
- [ ] Create `/admin/mutual-funds` - MF Product Management
- [ ] Create `/admin/insurance` - Insurance Product Management
- [ ] Each with: Product Matrix, Rate Management, Analytics

### 4. Insurance Module (New)
- [ ] Insurance entity
- [ ] Insurance controller
- [ ] Insurance service
- [ ] Product types: Life, Health, Auto, Home
- [ ] Premium calculator
- [ ] Coverage matrix

### 5. Customer Features
- [ ] Mutual Funds page with Indian stocks
  - Reliance Industries
  - TCS
  - HDFC Bank
  - Infosys
  - ICICI Bank
  - Bharti Airtel
  - ITC
  - State Bank of India
- [ ] Exchange rate sheet on all pages
  - INR, USD, EUR, GBP, JPY, CNY, SGD, AUD, KWD
  - Real-time rates (or mock data)

### 6. UI Consistency
- [ ] Apply new color scheme to ALL pages
- [ ] Fluid dynamics animations everywhere
- [ ] Consistent glass morphism
- [ ] Elegant transitions
- [ ] Unified navigation

## Pages to Update

### Homepage
- Rebrand to Sterling
- Update colors
- 4 services: Deposits, Lending, Mutual Funds, Insurance

### About Page
- Sterling International branding
- Environmental commitment
- Cultural commitment
- New colors

### Login/Register
- Sterling branding
- New color scheme
- Fluid animations

### Admin Pages
1. Dashboard - Overview of all 4 modules
2. Deposits Management
3. Lending Management
4. Mutual Funds Management (NEW)
5. Insurance Management (NEW)
6. User Management
7. Analytics

### Customer Pages
1. Dashboard
2. My Deposits
3. My Loans
4. My Mutual Funds (with stock list)
5. My Insurance
6. Exchange Rates

## Technical Implementation

### Controllers Needed
```java
- AdminDepositController
- AdminLendingController  
- AdminMutualFundController (NEW)
- AdminInsuranceController (NEW)
- CustomerMutualFundController (NEW)
- CustomerInsuranceController (NEW)
```

### Entities Needed
```java
- InsuranceProduct
- InsurancePolicy
- MutualFund
- MutualFundInvestment
- ExchangeRate
```

### Services Needed
```java
- InsuranceProductService
- InsurancePolicyService
- MutualFundService
- ExchangeRateService
```

## Priority Order
1. Fix routing (DONE)
2. Rebrand colors and name
3. Create separate admin pages
4. Add insurance module
5. Add mutual funds features
6. Add exchange rates
7. Apply consistent theme
