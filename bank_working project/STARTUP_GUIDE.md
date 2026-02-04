# 🚀 CashCached Application Startup Guide

## Prerequisites Checklist

### ✅ Required Software
- [x] Java 17 or higher
- [x] MySQL Server (running on port 3306)
- [x] Maven 3.8+
- [ ] Redis Server (optional - will fallback to in-memory cache)

### ✅ Database Configuration
**Current Settings:**
- Database: `fd_simulator`
- Host: `localhost:3306`
- Username: `root`
- Password: `Aarav`

## 🔧 Step-by-Step Startup

### Step 1: Start MySQL
```bash
# Verify MySQL is running
mysql -u root -p
# Password: Aarav

# The database will be auto-created on first run
```

### Step 2: Start Redis (Optional)
```powershell
# If you have Redis installed, start it:
.\start-redis.ps1

# OR manually:
redis-server

# If Redis is not available, the app will use in-memory cache
```

### Step 3: Build the Application
```powershell
# Clean and build
mvn clean install -DskipTests

# OR with tests
mvn clean install
```

### Step 4: Run the Application
```powershell
# Option 1: Using Maven
mvn spring-boot:run

# Option 2: Using JAR
java -jar target/fd-simulator-0.0.1-SNAPSHOT.jar
```

## 🌐 Access URLs

### Main Application
```
Base URL: http://localhost:8080/fd-simulator
```

### Key Pages

#### Public Pages
- **Homepage**: http://localhost:8080/fd-simulator/cashcached
- **Login**: http://localhost:8080/fd-simulator/login
- **Register**: http://localhost:8080/fd-simulator/register
- **FD Calculator**: http://localhost:8080/fd-simulator/fd-calculator
- **Loan Calculator**: http://localhost:8080/fd-simulator/loan-calculator

#### Admin Pages (Login as Admin)
- **Admin Dashboard**: http://localhost:8080/fd-simulator/admin/dashboard
- **Product Management**: http://localhost:8080/fd-simulator/admin/products
- **Lending Management**: http://localhost:8080/fd-simulator/admin/lending
- **User Management**: http://localhost:8080/fd-simulator/admin/users
- **Batch Processing**: http://localhost:8080/fd-simulator/admin/batch-processing
- **Analytics**: http://localhost:8080/fd-simulator/admin/analytics

#### Customer Pages (Login as Retail Customer)
- **Customer Dashboard**: http://localhost:8080/fd-simulator/customer/dashboard
- **Lending Dashboard**: http://localhost:8080/fd-simulator/customer/lending

#### Corporate Pages (Login as Corporate Customer)
- **Corporate Dashboard**: http://localhost:8080/fd-simulator/corporate/dashboard

#### API Documentation
- **Swagger UI**: http://localhost:8080/fd-simulator/swagger-ui.html
- **API Docs**: http://localhost:8080/fd-simulator/v3/api-docs

## 👥 Default Users

### Admin User
```
Username: admin
Password: admin123
Role: ADMIN
```

### Retail Customer
```
Username: customer
Password: customer123
Role: RETAIL_CUSTOMER
```

### Corporate Customer
```
Username: corporate
Password: corporate123
Role: CORPORATE_CUSTOMER
```

## 🔍 Testing Checklist

### 1. Homepage
- [ ] Binary matrix effect loads
- [ ] Navigation works
- [ ] Language switcher functions
- [ ] Responsive design

### 2. Authentication
- [ ] Login page loads
- [ ] Can login as admin
- [ ] Can login as retail customer
- [ ] Can login as corporate customer
- [ ] Logout works

### 3. Admin Dashboard
- [ ] Dashboard loads with statistics
- [ ] Product management works
- [ ] Lending management accessible
- [ ] User management functions
- [ ] Batch processing works

### 4. Customer Dashboard (Retail)
- [ ] Binary circle effect displays
- [ ] Profile section shows
- [ ] Statistics load correctly
- [ ] Can view available products
- [ ] Can apply for loans
- [ ] Loan calculator accessible

### 5. Corporate Dashboard
- [ ] Binary circle effect (gold theme)
- [ ] Line of Credit section
- [ ] Corporate products visible
- [ ] Bulk operations available
- [ ] Analytics display

### 6. Lending Module
- [ ] Loan calculator works
- [ ] EMI calculation accurate
- [ ] Amortization schedule displays
- [ ] Can create lending products (admin)
- [ ] Can subscribe to loans (customer)
- [ ] Multi-language support works

### 7. Redis Caching
- [ ] Redis connection successful (or fallback)
- [ ] Cache sync indicator shows
- [ ] Data syncs properly

## 🐛 Common Issues & Solutions

### Issue 1: Port Already in Use
```
Error: Port 8080 is already in use
Solution: Change port in application.yml or kill process on 8080
```

### Issue 2: MySQL Connection Failed
```
Error: Could not connect to MySQL
Solution: 
1. Verify MySQL is running
2. Check username/password in application.yml
3. Ensure database exists or createDatabaseIfNotExist=true
```

### Issue 3: Redis Connection Failed
```
Warning: Redis is not available - falling back to in-memory cache
Solution: This is OK! App will work with in-memory cache
To fix: Start Redis server
```

### Issue 4: Build Failures
```
Error: Build failed
Solution:
1. mvn clean
2. Delete target folder
3. mvn install -U (force update dependencies)
```

### Issue 5: Thymeleaf Template Not Found
```
Error: Template not found
Solution: Check that templates are in src/main/resources/templates/
```

## 📊 Monitoring

### Application Logs
```powershell
# Logs will appear in console
# Look for:
✅ "Started FdSimulatorApplication"
✅ "Redis is available - using Redis cache"
⚠️ "Redis is not available - falling back to in-memory cache"
```

### Health Check
```
GET http://localhost:8080/fd-simulator/actuator/health
```

## 🎨 Frontend Testing

### Pages to Test

1. **Homepage** (`/cashcached`)
   - Modern design
   - Smooth animations
   - Product showcase
   - Call-to-action buttons

2. **Loan Calculator** (`/loan-calculator`)
   - Binary matrix background
   - Interactive sliders
   - Real-time EMI calculation
   - Amortization schedule table
   - Charts display
   - Multi-language switcher

3. **Customer Lending Dashboard** (`/customer/lending`)
   - Binary circle effect (top-right)
   - Profile section
   - Statistics cards
   - Loan cards with hover effects
   - Tabs (Active, Pending, History, Products)
   - Analytics charts

4. **Admin Lending Management** (`/admin/lending`)
   - Product CRUD operations
   - Rate matrix management
   - Batch processing
   - Real-time sync indicator
   - Statistics grid

## 🔐 Security Notes

- JWT tokens expire after 2 minutes (configurable)
- Session timeout: 2 minutes
- OAuth2 Google login available (configure client ID/secret)
- Role-based access control enforced

## 📝 API Testing

### Sample API Calls

#### Get All Lending Products
```bash
curl http://localhost:8080/fd-simulator/api/lending/products
```

#### Calculate Loan
```bash
curl -X POST http://localhost:8080/fd-simulator/api/lending/calculator/calculate \
  -H "Content-Type: application/json" \
  -d '{
    "loanAmount": 500000,
    "tenureMonths": 60,
    "interestRate": 10.5
  }'
```

#### Get Active Products
```bash
curl http://localhost:8080/fd-simulator/api/lending/products/active
```

## 🎯 Success Indicators

### Application Started Successfully When You See:
```
✅ Tomcat started on port(s): 8080
✅ Started FdSimulatorApplication
✅ Redis is available (or fallback message)
✅ Hibernate: create table if not exists...
✅ No error stack traces
```

### Frontend Working When:
```
✅ Binary matrix effect animates smoothly
✅ Binary circle displays near profile
✅ All cards and buttons respond to hover
✅ Charts render correctly
✅ Language switching works
✅ No console errors in browser
```

## 🚨 Emergency Commands

### Stop Application
```
Ctrl + C (in terminal)
```

### Force Kill (if needed)
```powershell
# Find process on port 8080
netstat -ano | findstr :8080

# Kill process
taskkill /PID <PID> /F
```

### Reset Database
```sql
DROP DATABASE fd_simulator;
-- Restart application (will recreate)
```

### Clear Redis Cache
```bash
redis-cli FLUSHALL
```

## 📞 Support

If you encounter issues:
1. Check console logs for errors
2. Verify all prerequisites are met
3. Check browser console (F12) for frontend errors
4. Review this guide's troubleshooting section

## 🎉 Ready to Test!

Once the application starts successfully:
1. Open browser to http://localhost:8080/fd-simulator/cashcached
2. Test the binary effects on customer/corporate dashboards
3. Try the loan calculator
4. Test all three user roles
5. Report any errors you find!

---

**Last Updated:** October 30, 2025
**Application Version:** 2.0.0
**Status:** Ready for Testing
