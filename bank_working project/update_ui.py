import os
from pathlib import Path

def create_modern_ui(base_dir):
    """Create modern UI components for the application"""
    static_dir = os.path.join(base_dir, 'src', 'main', 'resources', 'static')
    templates_dir = os.path.join(base_dir, 'src', 'main', 'resources', 'templates')
    
    # Create directories if they don't exist
    os.makedirs(os.path.join(static_dir, 'css'), exist_ok=True)
    os.makedirs(os.path.join(static_dir, 'js'), exist_ok=True)
    os.makedirs(os.path.join(static_dir, 'images'), exist_ok=True)
    
    # Create main CSS file
    create_main_css(static_dir)
    
    # Create main JavaScript file
    create_main_js(static_dir)
    
    # Update index page
    update_index_page(templates_dir)
    
    # Create dashboard page
    create_dashboard_page(templates_dir)
    
    print("UI updated with modern design.")

def create_main_css(static_dir):
    """Create main CSS file with modern styling"""
    css_content = """:root {
    --primary-color: #2563eb;
    --secondary-color: #1e40af;
    --accent-color: #3b82f6;
    --background-color: #f8fafc;
    --text-color: #1e293b;
    --light-gray: #f1f5f9;
    --border-color: #e2e8f0;
    --success-color: #10b981;
    --warning-color: #f59e0b;
    --error-color: #ef4444;
}

* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
}

body {
    font-family: 'Inter', -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif;
    background-color: var(--background-color);
    color: var(--text-color);
    line-height: 1.5;
}

.container {
    max-width: 1200px;
    margin: 0 auto;
    padding: 0 1rem;
}

/* Typography */
h1, h2, h3, h4, h5, h6 {
    font-weight: 600;
    line-height: 1.2;
    margin-bottom: 1rem;
}

h1 { font-size: 2.5rem; }
h2 { font-size: 2rem; }
h3 { font-size: 1.75rem; }
h4 { font-size: 1.5rem; }

p {
    margin-bottom: 1rem;
}

/* Buttons */
.btn {
    display: inline-flex;
    align-items: center;
    justify-content: center;
    padding: 0.5rem 1rem;
    border-radius: 0.375rem;
    font-weight: 500;
    text-align: center;
    transition: all 0.2s ease;
    cursor: pointer;
    border: 1px solid transparent;
}

.btn-primary {
    background-color: var(--primary-color);
    color: white;
}

.btn-primary:hover {
    background-color: var(--secondary-color);
}

.btn-outline {
    background-color: transparent;
    border: 1px solid var(--primary-color);
    color: var(--primary-color);
}

.btn-outline:hover {
    background-color: rgba(37, 99, 235, 0.1);
}

/* Forms */
.form-group {
    margin-bottom: 1rem;
}

.form-label {
    display: block;
    margin-bottom: 0.5rem;
    font-weight: 500;
}

.form-control {
    width: 100%;
    padding: 0.5rem 0.75rem;
    border: 1px solid var(--border-color);
    border-radius: 0.375rem;
    font-size: 1rem;
    transition: border-color 0.2s ease;
}

.form-control:focus {
    outline: none;
    border-color: var(--primary-color);
    box-shadow: 0 0 0 3px rgba(37, 99, 235, 0.1);
}

/* Cards */
.card {
    background-color: white;
    border-radius: 0.5rem;
    box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
    padding: 1.5rem;
    margin-bottom: 1.5rem;
}

/* Navigation */
.navbar {
    background-color: white;
    box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
    padding: 1rem 0;
    position: sticky;
    top: 0;
    z-index: 50;
}

.nav-container {
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.nav-logo {
    font-size: 1.5rem;
    font-weight: 700;
    color: var(--primary-color);
    text-decoration: none;
}

.nav-links {
    display: flex;
    gap: 1.5rem;
}

.nav-link {
    color: var(--text-color);
    text-decoration: none;
    font-weight: 500;
    transition: color 0.2s ease;
}

.nav-link:hover {
    color: var(--primary-color);
}

/* Dashboard */
.dashboard {
    display: grid;
    grid-template-columns: 250px 1fr;
    min-height: calc(100vh - 4rem);
}

.sidebar {
    background-color: white;
    border-right: 1px solid var(--border-color);
    padding: 1.5rem 0;
}

.sidebar-nav {
    display: flex;
    flex-direction: column;
    gap: 0.5rem;
    padding: 0 1rem;
}

.sidebar-link {
    display: flex;
    align-items: center;
    gap: 0.75rem;
    padding: 0.75rem 1rem;
    border-radius: 0.375rem;
    color: var(--text-color);
    text-decoration: none;
    transition: all 0.2s ease;
}

.sidebar-link:hover {
    background-color: var(--light-gray);
}

.sidebar-link.active {
    background-color: rgba(37, 99, 235, 0.1);
    color: var(--primary-color);
    font-weight: 500;
}

.main-content {
    padding: 2rem;
}

/* Stats Grid */
.stats-grid {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
    gap: 1.5rem;
    margin-bottom: 2rem;
}

.stat-card {
    background-color: white;
    border-radius: 0.5rem;
    padding: 1.5rem;
    box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}

.stat-value {
    font-size: 1.875rem;
    font-weight: 700;
    margin: 0.5rem 0;
}

.stat-label {
    color: #64748b;
    font-size: 0.875rem;
}

/* Tables */
.table-container {
    background-color: white;
    border-radius: 0.5rem;
    box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
    overflow: hidden;
}

table {
    width: 100%;
    border-collapse: collapse;
}

th, td {
    padding: 1rem;
    text-align: left;
    border-bottom: 1px solid var(--border-color);
}

th {
    background-color: var(--light-gray);
    font-weight: 600;
    text-transform: uppercase;
    font-size: 0.75rem;
    letter-spacing: 0.05em;
}

tr:last-child td {
    border-bottom: none;
}

/* Responsive */
@media (max-width: 768px) {
    .dashboard {
        grid-template-columns: 1fr;
    }
    
    .sidebar {
        display: none;
    }
    
    .stats-grid {
        grid-template-columns: 1fr;
    }
}
"""
    
    with open(os.path.join(static_dir, 'css', 'main.css'), 'w') as f:
        f.write(css_content)

def create_main_js(static_dir):
    """Create main JavaScript file"""
    js_content = """// Main JavaScript file for CashCached

document.addEventListener('DOMContentLoaded', function() {
    // Initialize tooltips
    const tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
    tooltipTriggerList.map(function (tooltipTriggerEl) {
        return new bootstrap.Tooltip(tooltipTriggerEl);
    });
    
    // Handle mobile menu toggle
    const mobileMenuButton = document.getElementById('mobile-menu-button');
    const mobileMenu = document.getElementById('mobile-menu');
    
    if (mobileMenuButton && mobileMenu) {
        mobileMenuButton.addEventListener('click', function() {
            mobileMenu.classList.toggle('hidden');
        });
    }
    
    // Handle form submissions with fetch API
    const forms = document.querySelectorAll('form[data-ajax="true"]');
    forms.forEach(form => {
        form.addEventListener('submit', async function(e) {
            e.preventDefault();
            
            const formData = new FormData(form);
            const submitButton = form.querySelector('[type="submit"]');
            const originalButtonText = submitButton.innerHTML;
            
            try {
                // Show loading state
                submitButton.disabled = true;
                submitButton.innerHTML = 'Processing...';
                
                const response = await fetch(form.action, {
                    method: form.method,
                    body: formData,
                    headers: {
                        'Accept': 'application/json'
                    }
                });
                
                const data = await response.json();
                
                if (response.ok) {
                    // Handle success
                    showToast('Success', 'Operation completed successfully', 'success');
                    if (form.dataset.redirect) {
                        window.location.href = form.dataset.redirect;
                    }
                } else {
                    // Handle error
                    const errorMessage = data.message || 'An error occurred';
                    showToast('Error', errorMessage, 'error');
                }
            } catch (error) {
                console.error('Error:', error);
                showToast('Error', 'An unexpected error occurred', 'error');
            } finally {
                // Reset button state
                submitButton.disabled = false;
                submitButton.innerHTML = originalButtonText;
            }
        });
    });
});

// Show toast notification
function showToast(title, message, type = 'info') {
    const toastContainer = document.getElementById('toast-container');
    if (!toastContainer) return;
    
    const toast = document.createElement('div');
    toast.className = `toast ${type}`;
    toast.innerHTML = `
        <div class="toast-header">
            <strong class="toast-title">${title}</strong>
            <button type="button" class="toast-close">&times;</button>
        </div>
        <div class="toast-body">${message}</div>
    `;
    
    toastContainer.appendChild(toast);
    
    // Auto remove toast after 5 seconds
    setTimeout(() => {
        toast.classList.add('show');
        setTimeout(() => {
            toast.classList.remove('show');
            setTimeout(() => {
                toast.remove();
            }, 300);
        }, 5000);
    }, 100);
    
    // Close button
    const closeButton = toast.querySelector('.toast-close');
    if (closeButton) {
        closeButton.addEventListener('click', () => {
            toast.classList.remove('show');
            setTimeout(() => {
                toast.remove();
            }, 300);
        });
    }
}
"""
    
    with open(os.path.join(static_dir, 'js', 'main.js'), 'w') as f:
        f.write(js_content)

def update_index_page(templates_dir):
    """Update the main index page"""
    index_content = """<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org" lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>CashCached - Modern Banking Solution</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&display=swap" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css">
    <link rel="stylesheet" th:href="@{/css/main.css}">
</head>
<body>
    <!-- Navigation -->
    <nav class="navbar">
        <div class="container">
            <div class="nav-container">
                <a href="/" class="nav-logo">CashCached</a>
                <div class="d-flex align-items-center d-md-none">
                    <button class="btn btn-outline-primary me-2">Login</button>
                    <button class="btn btn-primary">Sign Up</button>
                    <button id="mobile-menu-button" class="ms-3 p-2 border-0 bg-transparent">
                        <i class="bi bi-list" style="font-size: 1.5rem;"></i>
                    </button>
                </div>
                <div class="d-none d-md-flex align-items-center">
                    <div class="nav-links me-4">
                        <a href="#features" class="nav-link">Features</a>
                        <a href="#pricing" class="nav-link">Pricing</a>
                        <a href="#about" class="nav-link">About</a>
                        <a href="#contact" class="nav-link">Contact</a>
                    </div>
                    <div class="d-flex gap-2">
                        <a href="/login" class="btn btn-outline-primary">Login</a>
                        <a href="/register" class="btn btn-primary">Sign Up</a>
                    </div>
                </div>
            </div>
        </div>
    </nav>

    <!-- Mobile Menu -->
    <div id="mobile-menu" class="d-md-none hidden">
        <div class="container py-4">
            <a href="#features" class="d-block py-2">Features</a>
            <a href="#pricing" class="d-block py-2">Pricing</a>
            <a href="#about" class="d-block py-2">About</a>
            <a href="#contact" class="d-block py-2">Contact</a>
        </div>
    </div>

    <!-- Hero Section -->
    <section class="py-12 bg-gradient-primary text-white">
        <div class="container">
            <div class="row align-items-center">
                <div class="col-lg-6">
                    <h1 class="display-4 fw-bold mb-4">Modern Banking for the Digital Age</h1>
                    <p class="lead mb-5">Experience seamless banking with our cutting-edge platform designed for both individuals and businesses.</p>
                    <div class="d-flex gap-3">
                        <a href="/register" class="btn btn-light btn-lg">Get Started</a>
                        <a href="#features" class="btn btn-outline-light btn-lg">Learn More</a>
                    </div>
                </div>
                <div class="col-lg-6 d-none d-lg-block">
                    <img src="https://via.placeholder.com/600x400" alt="Banking App" class="img-fluid rounded-3 shadow">
                </div>
            </div>
        </div>
    </section>

    <!-- Features Section -->
    <section id="features" class="py-12">
        <div class="container">
            <div class="text-center mb-8">
                <h2 class="text-3xl font-bold">Powerful Features</h2>
                <p class="text-gray-600 mt-2">Everything you need to manage your finances in one place</p>
            </div>
            
            <div class="row g-4">
                <div class="col-md-4">
                    <div class="card h-100">
                        <div class="card-body text-center">
                            <div class="text-primary mb-3">
                                <i class="bi bi-cash-coin" style="font-size: 2rem;"></i>
                            </div>
                            <h3 class="h5 mb-3">Easy Transfers</h3>
                            <p class="text-muted">Send and receive money instantly with just a few clicks.</p>
                        </div>
                    </div>
                </div>
                <div class="col-md-4">
                    <div class="card h-100">
                        <div class="card-body text-center">
                            <div class="text-primary mb-3">
                                <i class="bi bi-graph-up" style="font-size: 2rem;"></i>
                            </div>
                            <h3 class="h5 mb-3">Smart Budgeting</h3>
                            <p class="text-muted">Track your spending and save more with our intelligent tools.</p>
                        </div>
                    </div>
                </div>
                <div class="col-md-4">
                    <div class="card h-100">
                        <div class="card-body text-center">
                            <div class="text-primary mb-3">
                                <i class="bi bi-shield-lock" style="font-size: 2rem;"></i>
                            </div>
                            <h3 class="h5 mb-3">Bank-Grade Security</h3>
                            <p class="text-muted">Your data is protected with enterprise-level security measures.</p>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <!-- CTA Section -->
    <section class="py-12 bg-light">
        <div class="container text-center">
            <h2 class="mb-4">Ready to get started?</h2>
            <p class="lead mb-5">Join thousands of satisfied customers who trust us with their finances.</p>
            <a href="/register" class="btn btn-primary btn-lg">Create Free Account</a>
        </div>
    </section>

    <!-- Footer -->
    <footer class="bg-dark text-white py-8">
        <div class="container">
            <div class="row">
                <div class="col-lg-4 mb-4">
                    <h3 class="h5 mb-4">CashCached</h3>
                    <p>Modern banking solutions for the digital age.</p>
                </div>
                <div class="col-lg-2 col-md-4 mb-4">
                    <h4 class="h6 mb-3">Company</h4>
                    <ul class="list-unstyled">
                        <li class="mb-2"><a href="#" class="text-white-50 text-decoration-none">About Us</a></li>
                        <li class="mb-2"><a href="#" class="text-white-50 text-decoration-none">Careers</a></li>
                        <li class="mb-2"><a href="#" class="text-white-50 text-decoration-none">Blog</a></li>
                    </ul>
                </div>
                <div class="col-lg-2 col-md-4 mb-4">
                    <h4 class="h6 mb-3">Products</h4>
                    <ul class="list-unstyled">
                        <li class="mb-2"><a href="#" class="text-white-50 text-decoration-none">Personal</a></li>
                        <li class="mb-2"><a href="#" class="text-white-50 text-decoration-none">Business</a></li>
                        <li class="mb-2"><a href="#" class="text-white-50 text-decoration-none">Enterprise</a></li>
                    </ul>
                </div>
                <div class="col-lg-2 col-md-4 mb-4">
                    <h4 class="h6 mb-3">Support</h4>
                    <ul class="list-unstyled">
                        <li class="mb-2"><a href="#" class="text-white-50 text-decoration-none">Help Center</a></li>
                        <li class="mb-2"><a href="#" class="text-white-50 text-decoration-none">Contact Us</a></li>
                        <li class="mb-2"><a href="#" class="text-white-50 text-decoration-none">Security</a></li>
                    </ul>
                </div>
                <div class="col-lg-2">
                    <h4 class="h6 mb-3">Follow Us</h4>
                    <div class="d-flex gap-3">
                        <a href="#" class="text-white-50"><i class="bi bi-facebook"></i></a>
                        <a href="#" class="text-white-50"><i class="bi bi-twitter"></i></a>
                        <a href="#" class="text-white-50"><i class="bi bi-linkedin"></i></a>
                        <a href="#" class="text-white-50"><i class="bi bi-instagram"></i></a>
                    </div>
                </div>
            </div>
            <hr class="my-4 bg-secondary">
            <div class="row">
                <div class="col-md-6 text-center text-md-start">
                    <p class="mb-0">&copy; 2023 CashCached. All rights reserved.</p>
                </div>
                <div class="col-md-6 text-center text-md-end">
                    <a href="#" class="text-white-50 text-decoration-none me-3">Privacy Policy</a>
                    <a href="#" class="text-white-50 text-decoration-none me-3">Terms of Service</a>
                    <a href="#" class="text-white-50 text-decoration-none">Cookie Policy</a>
                </div>
            </div>
        </div>
    </footer>

    <!-- Toast Container -->
    <div id="toast-container" class="position-fixed bottom-0 end-0 p-3" style="z-index: 11"></div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script th:src="@{/js/main.js}"></script>
</body>
</html>
"""
    
    with open(os.path.join(templates_dir, 'index.html'), 'w') as f:
        f.write(index_content)

def create_dashboard_page(templates_dir):
    """Create a modern dashboard page"""
    dashboard_content = """<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org" xmlns:sec="http://www.thymeleaf.org/extras/spring-security"
      lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - CashCached</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&display=swap" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css">
    <link rel="stylesheet" th:href="@{/css/main.css}">
</head>
<body>
    <div class="dashboard">
        <!-- Sidebar -->
        <aside class="sidebar d-none d-md-block">
            <div class="p-4">
                <h1 class="h4 fw-bold mb-4">CashCached</h1>
                <nav class="sidebar-nav">
                    <a href="/dashboard" class="sidebar-link active">
                        <i class="bi bi-speedometer2"></i>
                        <span>Dashboard</span>
                    </a>
                    <a href="/accounts" class="sidebar-link">
                        <i class="bi bi-wallet2"></i>
                        <span>Accounts</span>
                    </a>
                    <a href="/transactions" class="sidebar-link">
                        <i class="bi bi-arrow-left-right"></i>
                        <span>Transactions</span>
                    </a>
                    <a href="/transfers" class="sidebar-link">
                        <i class="bi bi-send"></i>
                        <span>Transfers</span>
                    </a>
                    <a href="/payments" class="sidebar-link">
                        <i class="bi bi-credit-card"></i>
                        <span>Payments</span>
                    </a>
                    <a href="/loans" class="sidebar-link">
                        <i class="bi bi-cash-stack"></i>
                        <span>Loans</span>
                    </a>
                    <a href="/deposits" class="sidebar-link">
                        <i class="bi bi-piggy-bank"></i>
                        <span>Deposits</span>
                    </a>
                    <a href="/cards" class="sidebar-link">
                        <i class="bi bi-credit-card-2-front"></i>
                        <span>Cards</span>
                    </a>
                    <a href="/settings" class="sidebar-link mt-4">
                        <i class="bi bi-gear"></i>
                        <span>Settings</span>
                    </a>
                    <form th:action="@{/logout}" method="post" class="mt-4">
                        <button type="submit" class="sidebar-link w-100 text-start bg-transparent border-0">
                            <i class="bi bi-box-arrow-right"></i>
                            <span>Logout</span>
                        </button>
                    </form>
                </nav>
            </div>
        </aside>

        <!-- Main Content -->
        <main class="main-content">
            <!-- Top Navigation -->
            <header class="d-flex justify-content-between align-items-center mb-5">
                <h1 class="h3 mb-0">Dashboard</h1>
                <div class="d-flex align-items-center gap-3">
                    <div class="position-relative">
                        <button class="btn btn-light rounded-circle p-2" type="button" id="notificationButton"
                                data-bs-toggle="dropdown" aria-expanded="false">
                            <i class="bi bi-bell"></i>
                            <span class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger">
                                3
                            </span>
                        </button>
                        <ul class="dropdown-menu dropdown-menu-end" aria-labelledby="notificationButton">
                            <li><h6 class="dropdown-header">Notifications</h6></li>
                            <li><a class="dropdown-item" href="#">New transaction received</a></li>
                            <li><a class="dropdown-item" href="#">Payment processed</a></li>
                            <li><a class="dropdown-item" href="#">Account statement ready</a></li>
                        </ul>
                    </div>
                    <div class="dropdown
