# 💎 EMERALD Banking - Testing Guide

## ✅ Application is RUNNING!

**Status**: ✅ Started Successfully
**Port**: 8080
**Base URL**: `http://localhost:8080/fd-simulator`

---

## 🎯 PRIORITY TESTING - Start Here!

### 1. **NEW HOMEPAGE** ⭐⭐⭐
```
URL: http://localhost:8080/fd-simulator/cashcached
```

**What to Check:**
- [ ] EMERALD logo displays (💎 with green gradient)
- [ ] Dark black background with subtle green glow
- [ ] Hero section: "Premium Banking Redefined"
- [ ] Navigation bar sticky at top
- [ ] **FD Calculator** tab works
- [ ] **Loan Calculator** tab works
- [ ] Both calculators compute correctly
- [ ] "Get Started" button → Registration
- [ ] "Login" button → Login page
- [ ] 6 feature cards display
- [ ] Statistics section shows
- [ ] Footer with links
- [ ] Smooth animations
- [ ] Responsive on mobile

**Expected Result**: Stunning dark homepage with both calculators working inline

---

### 2. **REGISTRATION PAGE** ⭐⭐⭐
```
URL: http://localhost:8080/fd-simulator/register
```

**What to Check:**
- [ ] EMERALD branding (logo + colors)
- [ ] Dark theme consistent
- [ ] All form fields present:
  - Username
  - Email
  - Phone Number
  - Password
  - Confirm Password
  - Currency dropdown
  - Language dropdown
- [ ] Password validation works
- [ ] Form submits successfully
- [ ] Success message appears
- [ ] Redirects to login after 2 seconds
- [ ] Error messages show if validation fails

**Test Data:**
```
Username: testuser
Email: test@emerald.com
Phone: +919876543210
Password: test123
Currency: INR
Language: English
```

**Expected Result**: Registration completes, shows success, redirects to login

---

### 3. **LOGIN PAGE**
```
URL: http://localhost:8080/fd-simulator/login
```

**Test Credentials:**
```
Admin:
Username: admin
Password: admin123

Retail Customer:
Username: customer
Password: customer123

Corporate Customer:
Username: corporate
Password: corporate123
```

**What to Check:**
- [ ] Can login with test credentials
- [ ] Redirects to appropriate dashboard
- [ ] JWT token generated
- [ ] Session maintained

---

### 4. **CUSTOMER LENDING DASHBOARD** ⭐⭐⭐
```
URL: http://localhost:8080/fd-simulator/customer/lending
```

**What to Check:**
- [ ] **Binary matrix effect** animates in background
- [ ] **Binary circle** displays top-right near profile
- [ ] Profile section shows user info
- [ ] Statistics cards display:
  - Active Loans
  - Total Borrowed
  - Monthly EMI
  - Credit Score
- [ ] Tabs work: Active, Pending, History, Products
- [ ] Loan cards display properly
- [ ] "Apply for Loan" button works
- [ ] "Loan Calculator" button links correctly
- [ ] Charts render (if data exists)
- [ ] Hover effects on cards
- [ ] Smooth animations

**Expected Result**: Dark dashboard with binary effects, fully functional

---

### 5. **LOAN CALCULATOR**
```
URL: http://localhost:8080/fd-simulator/loan-calculator
```

**What to Check:**
- [ ] Binary matrix background
- [ ] Calculator form displays
- [ ] Sliders work
- [ ] EMI calculates correctly
- [ ] Amortization schedule shows
- [ ] Charts display
- [ ] Language switcher works
- [ ] "Apply Now" button works

**Test Calculation:**
```
Loan Amount: ₹500,000
Interest Rate: 10.5%
Tenure: 60 months
Expected EMI: ₹10,624
```

---

### 6. **ADMIN LENDING MANAGEMENT**
```
URL: http://localhost:8080/fd-simulator/admin/lending
(Login as admin first)
```

**What to Check:**
- [ ] Product list displays
- [ ] Can create new lending product
- [ ] Can edit existing product
- [ ] Can delete product
- [ ] Sync indicator works
- [ ] Statistics show correctly
- [ ] Batch operations available
- [ ] Rate matrix management
- [ ] Term profiles management

---

### 7. **CORPORATE DASHBOARD**
```
URL: http://localhost:8080/fd-simulator/corporate/dashboard
(Login as corporate first)
```

**What to Check:**
- [ ] Binary circle with GOLD theme
- [ ] Corporate-specific features
- [ ] Line of Credit section
- [ ] Corporate products only
- [ ] Bulk operations available

---

## 🐛 Known Issues to Report

### If You See These, Report Them:

1. **Homepage Issues:**
   - Calculators not computing
   - Buttons not clickable
   - Layout broken on mobile
   - Animations stuttering

2. **Registration Issues:**
   - Form not submitting
   - Error messages not showing
   - Not redirecting after success
   - API errors in console

3. **Dashboard Issues:**
   - Binary effects not animating
   - Binary circle not showing
   - Profile section missing
   - Statistics not loading
   - Charts not rendering

4. **General Issues:**
   - Console errors (F12)
   - Network failures
   - Slow performance
   - Memory leaks

---

## 📊 Testing Checklist

### Visual Testing
- [ ] EMERALD branding consistent everywhere
- [ ] Dark theme (pitch black background)
- [ ] Emerald green accents (#10b981)
- [ ] Smooth animations (0.3s transitions)
- [ ] Glass morphism effects
- [ ] Gradient text on titles
- [ ] Hover effects on cards/buttons
- [ ] Responsive on mobile/tablet/desktop

### Functional Testing
- [ ] Homepage calculators work
- [ ] Registration completes successfully
- [ ] Login works for all user types
- [ ] Dashboards load correctly
- [ ] Binary effects animate
- [ ] API calls succeed
- [ ] Forms validate properly
- [ ] Navigation works smoothly

### Performance Testing
- [ ] Page loads < 2 seconds
- [ ] Animations smooth (60fps)
- [ ] No console errors
- [ ] No memory leaks
- [ ] Binary effects don't lag

---

## 🎨 Visual Comparison

### OLD (CashCached)
- Blue/Purple theme
- Bright colors
- FD-only focus
- Basic UI
- No special effects

### NEW (EMERALD)
- ✅ Emerald green theme
- ✅ Dark minimalist
- ✅ Full banking services
- ✅ Binary matrix effects
- ✅ Glass morphism
- ✅ Smooth animations
- ✅ Modern, elegant

---

## 📸 Screenshots to Take

Please capture screenshots of:
1. Homepage (full page)
2. Homepage calculators (both tabs)
3. Registration page
4. Customer lending dashboard (with binary effects)
5. Loan calculator
6. Admin lending management
7. Any errors you encounter

---

## 🔍 Browser Console Checks

Open Developer Tools (F12) and check:

### Console Tab
- [ ] No red errors
- [ ] API calls successful (200 status)
- [ ] No warnings (yellow)

### Network Tab
- [ ] All resources load (200 status)
- [ ] API endpoints respond quickly
- [ ] No 404 errors
- [ ] No 500 errors

### Performance Tab
- [ ] Page load time < 2s
- [ ] FPS stays at 60
- [ ] Memory usage stable

---

## ✅ Success Criteria

### Homepage
✅ Dark theme with emerald accents
✅ Both calculators functional
✅ Smooth animations
✅ All links work
✅ Responsive design

### Registration
✅ Form submits successfully
✅ Validation works
✅ Success/error messages
✅ Redirects to login

### Dashboards
✅ Binary effects animate
✅ All data loads
✅ Charts render
✅ Navigation works
✅ Consistent branding

---

## 🚨 Critical Bugs to Report

**Priority 1 (Blocker):**
- Registration not working
- Login failing
- Dashboards not loading
- API errors

**Priority 2 (Major):**
- Binary effects not showing
- Calculators not computing
- Charts not rendering
- Navigation broken

**Priority 3 (Minor):**
- Visual glitches
- Animation stutters
- Mobile layout issues
- Console warnings

---

## 📞 Reporting Format

When reporting issues, please include:

```
**Issue**: [Brief description]
**Page**: [URL]
**Steps to Reproduce**:
1. Go to...
2. Click on...
3. See error...

**Expected**: [What should happen]
**Actual**: [What actually happens]
**Browser**: [Chrome/Firefox/etc]
**Screenshot**: [Attach if possible]
**Console Errors**: [Copy from F12]
```

---

## 🎉 What Should Work Perfectly

1. ✅ **Homepage**: Stunning, both calculators working
2. ✅ **Registration**: Complete flow working
3. ✅ **Login**: All user types
4. ✅ **Customer Dashboard**: Binary effects + full functionality
5. ✅ **Loan Calculator**: Accurate calculations
6. ✅ **Admin Panel**: Full management
7. ✅ **API**: All endpoints responding
8. ✅ **Branding**: EMERALD everywhere

---

## 🚀 Quick Test Flow

**5-Minute Test:**
1. Open homepage → Check design + calculators
2. Click Register → Create account
3. Login → Check dashboard
4. Check binary effects
5. Test loan calculator
6. Report any issues

**Complete Test (30 minutes):**
- Test all pages listed above
- Try all user roles
- Test all calculators
- Check all forms
- Verify all animations
- Test on mobile
- Check console for errors

---

**Happy Testing! Report all findings! 🎉**

---

**Last Updated**: October 30, 2025
**Version**: 3.0.0 - EMERALD
**Status**: Ready for Testing
