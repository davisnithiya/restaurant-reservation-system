const API_BASE_URL = 'http://localhost:8080/api';
let authToken = null;
let currentUser = null;

// Initialize
document.addEventListener('DOMContentLoaded', () => {
    setupEventListeners();
    loadAuthFromStorage();
});

// Event Listeners
function setupEventListeners() {
    // Auth tabs
    document.querySelectorAll('.tab-btn').forEach(btn => {
        btn.addEventListener('click', (e) => switchTab(e.target.dataset.tab));
    });

    // Login/Register forms
    document.getElementById('loginForm').addEventListener('submit', handleLogin);
    document.getElementById('registerForm').addEventListener('submit', handleRegister);

    // Login/Register/Logout buttons
    document.getElementById('loginBtn').addEventListener('click', () => {
        document.getElementById('authSection').style.display = 'flex';
        document.getElementById('mainSection').style.display = 'none';
    });
    
    document.getElementById('registerBtn').addEventListener('click', () => {
        switchTab('register');
        document.getElementById('authSection').style.display = 'flex';
        document.getElementById('mainSection').style.display = 'none';
    });

    document.getElementById('logoutBtn').addEventListener('click', handleLogout);

    // Load restaurants on page load
    loadRestaurants();
}

// Auth Functions
async function handleLogin(e) {
    e.preventDefault();
    const email = document.querySelector('#loginForm input[type="email"]').value;
    const password = document.querySelector('#loginForm input[type="password"]').value;

    try {
        const response = await fetch(`${API_BASE_URL}/auth/login`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ email, password })
        });

        if (!response.ok) throw new Error('Login failed');
        
        const data = await response.json();
        authToken = data.token;
        currentUser = data.user;
        
        localStorage.setItem('authToken', authToken);
        localStorage.setItem('currentUser', JSON.stringify(currentUser));
        
        showMessage('Login successful!', 'success');
        showMainContent();
        document.getElementById('loginForm').reset();
    } catch (error) {
        showMessage(error.message, 'error');
    }
}

async function handleRegister(e) {
    e.preventDefault();
    const email = document.querySelector('#registerForm input[type="email"]').value;
    const password = document.querySelector('#registerForm input[type="password"]').value;
    const fullName = document.querySelector('#registerForm input[type="text"]').value;
    const phoneNumber = document.querySelector('#registerForm input[type="tel"]').value;

    try {
        const response = await fetch(`${API_BASE_URL}/auth/register?email=${email}&password=${password}&fullName=${fullName}&phoneNumber=${phoneNumber}`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' }
        });

        if (!response.ok) throw new Error('Registration failed');
        
        showMessage('Registration successful! Please login.', 'success');
        switchTab('login');
        document.getElementById('registerForm').reset();
    } catch (error) {
        showMessage(error.message, 'error');
    }
}

function handleLogout() {
    authToken = null;
    currentUser = null;
    localStorage.removeItem('authToken');
    localStorage.removeItem('currentUser');
    
    document.getElementById('authSection').style.display = 'flex';
    document.getElementById('mainSection').style.display = 'none';
    document.getElementById('loginBtn').style.display = 'inline';
    document.getElementById('registerBtn').style.display = 'inline';
    document.getElementById('logoutBtn').style.display = 'none';
    
    showMessage('Logged out successfully', 'success');
}

function loadAuthFromStorage() {
    const token = localStorage.getItem('authToken');
    const user = localStorage.getItem('currentUser');
    
    if (token && user) {
        authToken = token;
        currentUser = JSON.parse(user);
        showMainContent();
    }
}

function showMainContent() {
    document.getElementById('authSection').style.display = 'none';
    document.getElementById('mainSection').style.display = 'block';
    document.getElementById('loginBtn').style.display = 'none';
    document.getElementById('registerBtn').style.display = 'none';
    document.getElementById('logoutBtn').style.display = 'inline';
}

// Tab switching
function switchTab(tabName) {
    document.querySelectorAll('.tab-content').forEach(el => el.classList.remove('active'));
    document.querySelectorAll('.tab-btn').forEach(el => el.classList.remove('active'));
    
    document.getElementById(`${tabName}Form`).classList.add('active');
    document.querySelector(`[data-tab="${tabName}"]`).classList.add('active');
}

// Restaurant Functions
async function loadRestaurants() {
    try {
        const response = await fetch(`${API_BASE_URL}/restaurants`);
        if (!response.ok) throw new Error('Failed to load restaurants');
        
        const restaurants = await response.json();
        displayRestaurants(restaurants);
    } catch (error) {
        console.error('Error loading restaurants:', error);
    }
}

function displayRestaurants(restaurants) {
    const container = document.getElementById('restaurantsList');
    container.innerHTML = '';

    if (restaurants.length === 0) {
        container.innerHTML = '<p>No restaurants found</p>';
        return;
    }

    restaurants.forEach(restaurant => {
        const card = document.createElement('div');
        card.className = 'restaurant-card';
        card.innerHTML = `
            <div class="restaurant-card-header">
                <h3>${restaurant.name}</h3>
                <p>${restaurant.description || 'Premium dining experience'}</p>
            </div>
            <div class="restaurant-card-body">
                <span class="cuisine-badge">${restaurant.cuisine}</span>
                <div class="restaurant-info">
                    <strong>📍 Address:</strong> ${restaurant.address}
                </div>
                <div class="restaurant-info">
                    <strong>📞 Phone:</strong> ${restaurant.phone}
                </div>
                <div class="restaurant-info">
                    <strong>🕐 Hours:</strong> ${restaurant.openingTime} - ${restaurant.closingTime}
                </div>
                <button class="btn-book" onclick="selectRestaurant(${restaurant.id}, '${restaurant.name}')">
                    Reserve a Table
                </button>
            </div>
        `;
        container.appendChild(card);
    });
}

function selectRestaurant(restaurantId, restaurantName) {
    if (!authToken) {
        showMessage('Please login to make a reservation', 'error');
        return;
    }

    document.getElementById('selectedRestaurantId').value = restaurantId;
    document.getElementById('bookingSection').style.display = 'block';
    document.querySelector('#bookingSection h2').textContent = `Reserve at ${restaurantName}`;
    document.getElementById('availabilityList').innerHTML = '';
}

async function searchRestaurants() {
    const searchInput = document.getElementById('searchInput').value;
    const cuisine = document.getElementById('cuisineSelect').value;

    try {
        let url = `${API_BASE_URL}/restaurants`;
        
        if (searchInput) {
            url = `${API_BASE_URL}/restaurants/search/name?name=${searchInput}`;
        } else if (cuisine) {
            url = `${API_BASE_URL}/restaurants/search/cuisine?cuisine=${cuisine}`;
        }

        const response = await fetch(url);
        if (!response.ok) throw new Error('Search failed');
        
        const restaurants = await response.json();
        displayRestaurants(restaurants);
    } catch (error) {
        showMessage(error.message, 'error');
    }
}

// Availability and Booking
async function checkAvailability() {
    const restaurantId = document.getElementById('selectedRestaurantId').value;
    const dateTime = document.getElementById('reservationDateTime').value;
    const guests = document.getElementById('numberOfGuests').value;

    if (!restaurantId || !dateTime || !guests) {
        showMessage('Please fill in all fields', 'error');
        return;
    }

    try {
        const response = await fetch(`${API_BASE_URL}/availability/check?restaurantId=${restaurantId}&reservationDateTime=${dateTime}&numberOfGuests=${guests}`);
        if (!response.ok) throw new Error('Failed to check availability');
        
        const availability = await response.json();
        displayAvailability(availability, restaurantId, dateTime, guests);
    } catch (error) {
        showMessage(error.message, 'error');
    }
}

function displayAvailability(availability, restaurantId, dateTime, guests) {
    const container = document.getElementById('availabilityList');
    container.innerHTML = '';

    if (availability.length === 0) {
        container.innerHTML = '<p>No tables available for the selected time</p>';
        return;
    }

    availability.forEach(table => {
        const card = document.createElement('div');
        card.className = `availability-card ${table.available ? 'available' : 'unavailable'}`;
        card.innerHTML = `
            <h4>Table ${table.tableNumber}</h4>
            <p><strong>Capacity:</strong> ${table.capacity} guests</p>
            <span class="availability-badge">${table.available ? 'Available' : 'Unavailable'}</span>
            <button class="btn-reserve" 
                    onclick="makeReservation(${restaurantId}, ${table.tableId}, '${dateTime}', ${guests})"
                    ${!table.available ? 'disabled' : ''}>
                ${table.available ? 'Reserve' : 'Not Available'}
            </button>
        `;
        container.appendChild(card);
    });
}

async function makeReservation(restaurantId, tableId, dateTime, numberOfGuests) {
    if (!authToken) {
        showMessage('Please login to make a reservation', 'error');
        return;
    }

    const specialRequests = prompt('Any special requests? (optional)');

    try {
        const response = await fetch(`${API_BASE_URL}/reservations`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${authToken}`
            },
            body: JSON.stringify({
                restaurantId: restaurantId,
                tableId: tableId,
                reservationDateTime: dateTime,
                numberOfGuests: parseInt(numberOfGuests),
                specialRequests: specialRequests || ''
            })
        });

        if (!response.ok) throw new Error('Failed to create reservation');
        
        const reservation = await response.json();
        showMessage('Reservation created successfully!', 'success');
        loadMyReservations();
        document.getElementById('bookingSection').style.display = 'none';
    } catch (error) {
        showMessage(error.message, 'error');
    }
}

// User Reservations
async function loadMyReservations() {
    if (!authToken) {
        showMessage('Please login to view reservations', 'error');
        return;
    }

    try {
        const response = await fetch(`${API_BASE_URL}/reservations/my-reservations`, {
            headers: { 'Authorization': `Bearer ${authToken}` }
        });

        if (!response.ok) throw new Error('Failed to load reservations');
        
        const reservations = await response.json();
        displayMyReservations(reservations);
    } catch (error) {
        showMessage(error.message, 'error');
    }
}

function displayMyReservations(reservations) {
    const container = document.getElementById('userReservations');
    container.innerHTML = '';

    if (reservations.length === 0) {
        container.innerHTML = '<p>You have no reservations yet</p>';
        return;
    }

    reservations.forEach(reservation => {
        const dateTime = new Date(reservation.reservationDateTime).toLocaleString();
        const card = document.createElement('div');
        card.className = 'reservation-card';
        card.innerHTML = `
            <h4>Reservation #${reservation.id}</h4>
            <div class="reservation-info">
                <strong>Date & Time:</strong> ${dateTime}
            </div>
            <div class="reservation-info">
                <strong>Guests:</strong> ${reservation.numberOfGuests}
            </div>
            <div class="reservation-info">
                <strong>Table:</strong> Table ${reservation.tableId}
            </div>
            <div class="reservation-info">
                <strong>Special Requests:</strong> ${reservation.specialRequests || 'None'}
            </div>
            <span class="status-badge status-${reservation.status.toLowerCase()}">
                ${reservation.status}
            </span>
            ${reservation.status === 'PENDING' || reservation.status === 'CONFIRMED' ? `
                <button class="btn-cancel-reservation" onclick="cancelReservation(${reservation.id})">
                    Cancel Reservation
                </button>
            ` : ''}
        `;
        container.appendChild(card);
    });
}

async function cancelReservation(reservationId) {
    if (!confirm('Are you sure you want to cancel this reservation?')) return;

    try {
        const response = await fetch(`${API_BASE_URL}/reservations/${reservationId}`, {
            method: 'DELETE',
            headers: { 'Authorization': `Bearer ${authToken}` }
        });

        if (!response.ok) throw new Error('Failed to cancel reservation');
        
        showMessage('Reservation cancelled successfully', 'success');
        loadMyReservations();
    } catch (error) {
        showMessage(error.message, 'error');
    }
}

// Utility Functions
function showMessage(message, type) {
    const div = document.createElement('div');
    div.className = `message ${type}`;
    div.textContent = message;
    
    document.body.insertBefore(div, document.body.firstChild);
    
    setTimeout(() => div.remove(), 3000);
}
