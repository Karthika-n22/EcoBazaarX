// API Configuration
const API_URL = 'http://localhost:8080/api';

// Utility Functions
function getToken() {
    return localStorage.getItem('token');
}

function getUserId() {
    return localStorage.getItem('userId');
}

function getUserRole() {
    return localStorage.getItem('role');
}

function isLoggedIn() {
    return !!getToken();
}

function logout() {
    localStorage.clear();
    window.location.href = '/login.html';
}

// API Request Helper
async function apiRequest(endpoint, method = 'GET', data = null) {
    const headers = {
        'Content-Type': 'application/json'
    };
    
    const token = getToken();
    if (token) {
        headers['Authorization'] = `Bearer ${token}`;
    }
    
    const config = {
        method,
        headers
    };
    
    if (data && method !== 'GET') {
        config.body = JSON.stringify(data);
    }
    
    try {
        const response = await fetch(`${API_URL}${endpoint}`, config);
        
        if (!response.ok) {
            // Only logout if user was authenticated and token is now invalid
            // Don't logout for anonymous requests (when no token was sent)
            if ((response.status === 401 || response.status === 403) && token) {
                logout();
                throw new Error('Unauthorized');
            }
            const errorText = await response.text();
            throw new Error(errorText || 'Request failed');
        }
        
        const contentType = response.headers.get('content-type');
        if (contentType && contentType.includes('application/json')) {
            return await response.json();
        }
        return null;
    } catch (error) {
        console.error('API Error:', error);
        throw error;
    }
}

// Show Alert Message
function showAlert(message, type = 'success') {
    const alertDiv = document.createElement('div');
    alertDiv.className = `alert alert-${type}`;
    alertDiv.textContent = message;
    
    const container = document.querySelector('.container') || document.body;
    container.insertBefore(alertDiv, container.firstChild);
    
    setTimeout(() => {
        alertDiv.remove();
    }, 3000);
}

// Format Currency
function formatCurrency(amount) {
    return `$${amount.toFixed(2)}`;
}

// Format Carbon
function formatCarbon(amount) {
    return `${amount.toFixed(2)} kg CO₂e`;
}

// Update Navigation
function updateNavigation() {
    const navLinks = document.querySelector('.nav-links');
    if (!navLinks) return;
    
    if (isLoggedIn()) {
        const role = getUserRole();
        let links = `
            <li><a href="/index.html">Home</a></li>
            <li><a href="/catalog.html">Products</a></li>
            <li><a href="/cart.html">Cart</a></li>
            <li><a href="/dashboard.html">Dashboard</a></li>
        `;
        
        if (role === 'SELLER' || role === 'ADMIN') {
            links += `<li><a href="/seller.html">My Products</a></li>`;
        }
        
        if (role === 'ADMIN') {
            links += `<li><a href="/admin.html">Admin</a></li>`;
        }
        
        links += `<li><a href="#" onclick="logout()">Logout</a></li>`;
        navLinks.innerHTML = links;
    } else {
        navLinks.innerHTML = `
            <li><a href="/index.html">Home</a></li>
            <li><a href="/catalog.html">Products</a></li>
            <li><a href="/login.html">Login</a></li>
            <li><a href="/register.html">Register</a></li>
        `;
    }
}

// Check Auth and Redirect
function requireAuth() {
    if (!isLoggedIn()) {
        window.location.href = '/login.html';
    }
}

// Initialize
document.addEventListener('DOMContentLoaded', () => {
    updateNavigation();
});
